// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.domain20180129.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link CreateIntlFixedPriceDomainOrderRequest} extends {@link RequestModel}
 *
 * <p>CreateIntlFixedPriceDomainOrderRequest</p>
 */
public class CreateIntlFixedPriceDomainOrderRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoPay")
    private Boolean autoPay;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ContactId")
    private Long contactId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Domain")
    private String domain;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpectedPrice")
    private Long expectedPrice;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProductType")
    private Integer productType;

    private CreateIntlFixedPriceDomainOrderRequest(Builder builder) {
        super(builder);
        this.autoPay = builder.autoPay;
        this.contactId = builder.contactId;
        this.domain = builder.domain;
        this.expectedPrice = builder.expectedPrice;
        this.productType = builder.productType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateIntlFixedPriceDomainOrderRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return autoPay
     */
    public Boolean getAutoPay() {
        return this.autoPay;
    }

    /**
     * @return contactId
     */
    public Long getContactId() {
        return this.contactId;
    }

    /**
     * @return domain
     */
    public String getDomain() {
        return this.domain;
    }

    /**
     * @return expectedPrice
     */
    public Long getExpectedPrice() {
        return this.expectedPrice;
    }

    /**
     * @return productType
     */
    public Integer getProductType() {
        return this.productType;
    }

    public static final class Builder extends Request.Builder<CreateIntlFixedPriceDomainOrderRequest, Builder> {
        private Boolean autoPay; 
        private Long contactId; 
        private String domain; 
        private Long expectedPrice; 
        private Integer productType; 

        private Builder() {
            super();
        } 

        private Builder(CreateIntlFixedPriceDomainOrderRequest request) {
            super(request);
            this.autoPay = request.autoPay;
            this.contactId = request.contactId;
            this.domain = request.domain;
            this.expectedPrice = request.expectedPrice;
            this.productType = request.productType;
        } 

        /**
         * <p>Specifies whether to enable automatic payment. Valid values:</p>
         * <ul>
         * <li><p>false: Manual payment. This is the default value.</p>
         * </li>
         * <li><p>true: Automatic payment.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder autoPay(Boolean autoPay) {
            this.putQueryParameter("AutoPay", autoPay);
            this.autoPay = autoPay;
            return this;
        }

        /**
         * <p>The ID of the contact.</p>
         * 
         * <strong>example:</strong>
         * <p>13350500</p>
         */
        public Builder contactId(Long contactId) {
            this.putQueryParameter("ContactId", contactId);
            this.contactId = contactId;
            return this;
        }

        /**
         * <p>The domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>appp16.com</p>
         */
        public Builder domain(String domain) {
            this.putQueryParameter("Domain", domain);
            this.domain = domain;
            return this;
        }

        /**
         * <p>The expected price.</p>
         * 
         * <strong>example:</strong>
         * <p>58.00</p>
         */
        public Builder expectedPrice(Long expectedPrice) {
            this.putQueryParameter("ExpectedPrice", expectedPrice);
            this.expectedPrice = expectedPrice;
            return this;
        }

        /**
         * <p>The product type.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder productType(Integer productType) {
            this.putQueryParameter("ProductType", productType);
            this.productType = productType;
            return this;
        }

        @Override
        public CreateIntlFixedPriceDomainOrderRequest build() {
            return new CreateIntlFixedPriceDomainOrderRequest(this);
        } 

    } 

}
