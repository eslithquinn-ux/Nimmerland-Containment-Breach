{
  name: "MissingNoite",
  megaStone: {"missingno:MissingNo": "missingno:MissingNo-Mega"},
  itemUser: ["missingno:MissingNo"],
  onTakeItem(item, source) { return !item.megaStone?.[source.baseSpecies.baseSpecies]; },
  gen: 6,
  isNonstandard: "Past"
}
