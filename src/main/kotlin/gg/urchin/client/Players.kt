package gg.urchin.client

import gg.urchin.api.Tag
import gg.urchin.api.TagType
import java.util.UUID

data class ListedPlayer(val uuid: UUID, val name: String, val textures: String?)

data class TaggedPlayer(val player: ListedPlayer, val account: UUID, val tags: List<Tag>, val displayName: String?) {
    private val typesByPriority = tags.map(Tag::type).sortedBy(TagType::priority)

    val shownTags: List<Tag>
        get() = shownTags(UrchinConfig::shows)

    val topShownType: TagType?
        get() = topShownType(UrchinConfig::shows)

    internal fun shownTags(shows: (TagType) -> Boolean): List<Tag> = tags.filter { shows(it.type) }

    internal fun topShownType(shows: (TagType) -> Boolean): TagType? = typesByPriority.firstOrNull(shows)
}
