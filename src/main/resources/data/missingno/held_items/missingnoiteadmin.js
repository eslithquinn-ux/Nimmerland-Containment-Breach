{
  name: "MissingNoite Admin",
  megaStone: {"missingno:MissingNoAdministrator": "missingno:MissingNoAdministrator-Mega"},
  itemUser: ["missingno:MissingNoAdministrator"],
  onTakeItem(item, source) { return !item.megaStone?.[source.baseSpecies.baseSpecies]; },
  gen: 6,
  isNonstandard: "Past"
}
