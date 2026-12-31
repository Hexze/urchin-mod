package gg.urchin.client

import gg.urchin.api.Tag
import gg.urchin.api.TagType
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test
import java.util.UUID

private val HIDDEN = setOf(TagType.CAUTION, TagType.REPLAYS_NEEDED)

private fun shown(type: TagType): Boolean = type !in HIDDEN

private fun taggedWith(vararg types: TagType): TaggedPlayer {
    val uuid = UUID.randomUUID()
    return TaggedPlayer(ListedPlayer(uuid, "Player", null), uuid, types.map { Tag(it.id) }, null)
}

class PlayersTest {
    @Test
    fun `the top shown tag skips hidden tags that outrank it`() {
        val player = taggedWith(TagType.REPLAYS_NEEDED, TagType.CAUTION, TagType.SNIPER)

        assertEquals(TagType.SNIPER, player.topShownType(::shown))
        assertEquals(listOf(TagType.SNIPER), player.shownTags(::shown).map(Tag::type))
    }

    @Test
    fun `a player with only hidden tags shows nothing`() {
        val player = taggedWith(TagType.CAUTION, TagType.REPLAYS_NEEDED)

        assertNull(player.topShownType(::shown))
        assertEquals(emptyList<Tag>(), player.shownTags(::shown))
    }

    @Test
    fun `the top shown tag is the highest priority one`() {
        assertEquals(TagType.CONFIRMED_CHEATER, taggedWith(TagType.CAUTION, TagType.CONFIRMED_CHEATER).topShownType { true })
    }
}
