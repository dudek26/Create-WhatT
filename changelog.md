------------------------------------------------------
Create: WhatT v1.3.1
------------------------------------------------------

### Added:

- New mod icon.

### Changed:

- Fetched player names are now stored locally for 7 days.
    - Stored names can be cleared with the `/whatt_client clear_stored_names` command.
    - Storage can be configured or completely disabled in the config.

### Fixed:

- Train right click menu will no longer appear if the player is selecting multiple chunks on map.

------------------------------------------------------
Create: WhatT v1.3.0
------------------------------------------------------

### Added:

- New Xaero's Minimap and Xaero's World Map compat features:
    - Train search menu.
    - New right-click menu for trains on map with options to copy train name / id, teleport to train and share its
      location as a (static) waypoint.

### Fixed:

- Improved reliability of fetching offline train owners.

------------------------------------------------------
Create: WhatT v1.2.0
------------------------------------------------------

### Added:

- Mod configuration menu.
- Train UUID can now be displayed in the tooltip (configurable, default: `false`).
- [Xaero's World Map] Added ability to copy train UUID on map.

### Changed:

- Previously implemented features for offline train owner names are now configurable:
    - name visibility,
    - name colour,
    - "sleep" icon visibility.

------------------------------------------------------
Create: WhatT v1.1.0
------------------------------------------------------

### Changed:

- Updated offline train owner tooltip:
    - Adjusted the colour to contrast better with online train owners.
    - Added a "sleep" icon next to offline train owner names.

### Fixed:

- Failing to fetch a player from Mojang's servers will no longer cause the name to stay as "..." forever.
    - Instead, they will be re-fetched after hovering the cursor over the train again a minute later.

------------------------------------------------------
Create: WhatT v1.0.0
------------------------------------------------------

### Initial Release:

- Added support for displaying the train owner on track map overlay, even if they're offline.
    - If the owner is offline, their name is fetched from Mojang's servers.
    - Tooltips for offline players are coloured red instead of blue.