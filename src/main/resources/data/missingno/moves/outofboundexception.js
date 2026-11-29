{
    num: -404002, name: "Out of bound exception", accuracy: true, basePower: 0,
    category: "Status", type: "Normal", pp: 5, priority: 0, target: "self", flags: {}, noSketch: true, secondary: null,
    onTry(source) {
        const species = (source.species.baseSpecies || source.species.name).replace(/[^a-z0-9]/gi, '').toLowerCase();
        if (species !== 'missingnomissingnoadministrator') {
            this.add('-fail', source); return false;
        }
    },
    onHit(target) {
        for (const stat of ['atk', 'def', 'spa', 'spd', 'spe', 'accuracy', 'evasion']) {
            const delta = 6 - target.boosts[stat];
            target.boosts[stat] = 6;
            this.add('-boost', target, stat, delta);
        }
    }
}
