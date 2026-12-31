# Changelog

All notable changes to Urchin are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.1.0] - 2026-12-31

### Added
- Minecraft 26.4.1 support
- "Enabled Tag Types" chooses which tags alert and show in chat, the tab list, and nametags. Confirmed Cheater tags always show

### Changed
- Caution and Replays Needed tags no longer alert or show by default. `/urchin <player>` still lists every tag

## [1.0.3] - 2026-12-12

### Changed
- Tags no longer show in /who by default, so overlays that read it see plain names. Turn on "/who List" under Labels to show them again

## [1.0.2] - 2026-12-08

### Changed
- Requests to the Urchin API identify the mod and its version in their user agent

## [1.0.1] - 2026-11-25

### Added
- Players in pregame lobbies are looked up when they chat

### Changed
- Nametags, the tab list and chat labels are faster with many tagged players

### Fixed
- Replay players with names longer than 14 characters are tagged
- Tags show above heads with Sarcio's nametag optimization on

## [1.0.0] - 2026-11-17

### Added
- Initial release
