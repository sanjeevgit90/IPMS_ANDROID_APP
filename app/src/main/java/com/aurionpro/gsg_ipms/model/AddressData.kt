package com.aurionpro.gsg_ipms.model

class AddressData(
        var address: String,
        var city: String,
        var state: String,
        var country: String,
        var postalCode: String,
        var knownName: String,
        var completeAddress: String,
) {
    constructor():this("","","","","","","")
    override fun toString(): String {
        return ("AddressData{" + "address='" + address + '\'' + ", city='" + city + '\'' + ", state='" + state + '\''
                + ", country='" + country + '\'' + ", postalCode='" + postalCode + '\'' + ", knownName='" + knownName
                + '\'' + ", completeAddress='" + completeAddress + '\'' + '}')
    }
}