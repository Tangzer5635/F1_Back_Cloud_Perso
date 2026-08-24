package net.ent.etnc.formule1.dto;

import java.util.List;

public record StatsResponse(
        long nombrePilotes,
        long nombreEcuries,
        long nombreNationalites,
        double ageMoyen,
        PiloteResponse plusJeune,
        PiloteResponse plusExperimente,
        List<RepartitionResponse> repartitionParEcurie
) {
}
