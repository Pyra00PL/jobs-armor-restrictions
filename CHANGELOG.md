# Changelog

## 1.2.0

- isolated restriction type evaluation to prevent crafting requirements from
  satisfying unrelated usage restrictions
- fixed combat, mining and equipment checks when an item has separate Smith
  and profession requirements

## 1.1.0

- changed armor handling to remove all disallowed pieces before returning them
- synchronized the inventory once after processing the full armor set
- passed both item stack and item type to Arc checks
- reduced server load by checking several times per second
