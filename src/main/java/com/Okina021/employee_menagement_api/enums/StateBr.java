package com.Okina021.employee_menagement_api.enums;

import lombok.Getter;

@Getter
public enum StateBr {
    AC("acre"),
    AL("alagoas"),
    AP("amapa"),
    AM("amazonas"),
    BA("bahia"),
    CE("ceara"),
    DF("distrito federal"),
    ES("espirito santo"),
    GO("goias"),
    MA("maranhao"),
    MT("mato grosso"),
    MS("mato grosso do sul"),
    MG("minas gerais"),
    PA("para"),
    PB("paraiba"),
    PR("parana"),
    PE("pernambuco"),
    PI("piaui"),
    RJ("rio de janeiro"),
    RN("rio grande do norte"),
    RS("rio grande do sul"),
    RO("rondonia"),
    RR("roraima"),
    SC("santa catarina"),
    SP("sao paulo"),
    SE("sergipe"),
    TO("tocantins");

    private final String state;

    StateBr(String state) {
        this.state = state;
    }

    public static StateBr fromState(String state) {
        for (StateBr stateBR : StateBr.values()) {
            if (stateBR.getState().equalsIgnoreCase(state)) {
                return stateBR;
            }
        }
        throw new IllegalArgumentException("State not found: " + state);
    }
}