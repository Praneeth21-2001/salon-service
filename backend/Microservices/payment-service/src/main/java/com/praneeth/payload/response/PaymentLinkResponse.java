package com.praneeth.payload.response;

public class PaymentLinkResponse {

    private String payment_link_url;
    private String getPaymnet_link_id;

    public String getPayment_link_url() {
        return payment_link_url;
    }

    public void setPayment_link_url(String payment_link_url) {
        this.payment_link_url = payment_link_url;
    }

    public String getGetPaymnet_link_id() {
        return getPaymnet_link_id;
    }

    public void setGetPaymnet_link_id(String getPaymnet_link_id) {
        this.getPaymnet_link_id = getPaymnet_link_id;
    }
}
