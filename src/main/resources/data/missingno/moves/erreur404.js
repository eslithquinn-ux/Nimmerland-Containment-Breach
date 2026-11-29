{
    num: -404001, name: "Erreur 404", accuracy: true, basePower: 0, damage: 1000000,
    category: "Special", type: "Normal", pp: 5, priority: 0, target: "normal",
    flags: {protect: 1}, noSketch: true, secondary: null,
    onTry(source) {
        const species = (source.species.baseSpecies || source.species.name).replace(/[^a-z0-9]/gi, '').toLowerCase();
        if (species !== 'missingnomissingnoadministrator') {
            this.add('-fail', source); return false;
        }
    }
}
