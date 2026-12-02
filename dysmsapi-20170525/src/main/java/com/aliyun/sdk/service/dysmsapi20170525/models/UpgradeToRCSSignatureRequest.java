// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20170525.models;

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
 * {@link UpgradeToRCSSignatureRequest} extends {@link RequestModel}
 *
 * <p>UpgradeToRCSSignatureRequest</p>
 */
public class UpgradeToRCSSignatureRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Category")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long category;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    @com.aliyun.core.annotation.Validation(required = true)
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Latitude")
    private String latitude;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Logo")
    @com.aliyun.core.annotation.Validation(required = true)
    private String logo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Longitude")
    private String longitude;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OfficeAddress")
    private String officeAddress;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceEmail")
    private String serviceEmail;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServicePhone")
    private String servicePhone;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceTerms")
    private String serviceTerms;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceWebsite")
    private String serviceWebsite;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String signName;

    private UpgradeToRCSSignatureRequest(Builder builder) {
        super(builder);
        this.category = builder.category;
        this.description = builder.description;
        this.latitude = builder.latitude;
        this.logo = builder.logo;
        this.longitude = builder.longitude;
        this.officeAddress = builder.officeAddress;
        this.serviceEmail = builder.serviceEmail;
        this.servicePhone = builder.servicePhone;
        this.serviceTerms = builder.serviceTerms;
        this.serviceWebsite = builder.serviceWebsite;
        this.signName = builder.signName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpgradeToRCSSignatureRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return category
     */
    public Long getCategory() {
        return this.category;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return latitude
     */
    public String getLatitude() {
        return this.latitude;
    }

    /**
     * @return logo
     */
    public String getLogo() {
        return this.logo;
    }

    /**
     * @return longitude
     */
    public String getLongitude() {
        return this.longitude;
    }

    /**
     * @return officeAddress
     */
    public String getOfficeAddress() {
        return this.officeAddress;
    }

    /**
     * @return serviceEmail
     */
    public String getServiceEmail() {
        return this.serviceEmail;
    }

    /**
     * @return servicePhone
     */
    public String getServicePhone() {
        return this.servicePhone;
    }

    /**
     * @return serviceTerms
     */
    public String getServiceTerms() {
        return this.serviceTerms;
    }

    /**
     * @return serviceWebsite
     */
    public String getServiceWebsite() {
        return this.serviceWebsite;
    }

    /**
     * @return signName
     */
    public String getSignName() {
        return this.signName;
    }

    public static final class Builder extends Request.Builder<UpgradeToRCSSignatureRequest, Builder> {
        private Long category; 
        private String description; 
        private String latitude; 
        private String logo; 
        private String longitude; 
        private String officeAddress; 
        private String serviceEmail; 
        private String servicePhone; 
        private String serviceTerms; 
        private String serviceWebsite; 
        private String signName; 

        private Builder() {
            super();
        } 

        private Builder(UpgradeToRCSSignatureRequest request) {
            super(request);
            this.category = request.category;
            this.description = request.description;
            this.latitude = request.latitude;
            this.logo = request.logo;
            this.longitude = request.longitude;
            this.officeAddress = request.officeAddress;
            this.serviceEmail = request.serviceEmail;
            this.servicePhone = request.servicePhone;
            this.serviceTerms = request.serviceTerms;
            this.serviceWebsite = request.serviceWebsite;
            this.signName = request.signName;
        } 

        /**
         * <p>The industry type number.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder category(Long category) {
            this.putQueryParameter("Category", category);
            this.category = category;
            return this;
        }

        /**
         * <p>The description. Must not contain double quotation marks, backslashes, or emoji.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Aliyun official Chatbot</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The latitude of the address location. Must be in numeric format with up to three decimal places.</p>
         * 
         * <strong>example:</strong>
         * <p>30.000</p>
         */
        public Builder latitude(String latitude) {
            this.putQueryParameter("Latitude", latitude);
            this.latitude = latitude;
            return this;
        }

        /**
         * <p>The fileKey of the logo image. Obtain this value by uploading the image through the <a href="~~GetOSSInfoForUploadFile~~">GetOSSInfoForUploadFile</a> operation. The logo image must not exceed 50 KB in size and must be 400 × 400 pixels.</p>
         * <p>This parameter is required.</p>
         */
        public Builder logo(String logo) {
            this.putQueryParameter("Logo", logo);
            this.logo = logo;
            return this;
        }

        /**
         * <p>The longitude of the address location. Must be in numeric format with up to three decimal places.</p>
         * 
         * <strong>example:</strong>
         * <p>120.000</p>
         */
        public Builder longitude(String longitude) {
            this.putQueryParameter("Longitude", longitude);
            this.longitude = longitude;
            return this;
        }

        /**
         * <p>The office address. Must not contain square brackets in Chinese or English.</p>
         * 
         * <strong>example:</strong>
         * <p>No.XX, XX Road, Xihu District, Hangzhou</p>
         */
        public Builder officeAddress(String officeAddress) {
            this.putQueryParameter("OfficeAddress", officeAddress);
            this.officeAddress = officeAddress;
            return this;
        }

        /**
         * <p>The service email address. Must not contain Chinese characters.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:service@example.com">service@example.com</a></p>
         */
        public Builder serviceEmail(String serviceEmail) {
            this.putQueryParameter("ServiceEmail", serviceEmail);
            this.serviceEmail = serviceEmail;
            return this;
        }

        /**
         * <p>The service phone number. Must not contain Chinese characters.</p>
         * 
         * <strong>example:</strong>
         * <p>400-800-****</p>
         */
        public Builder servicePhone(String servicePhone) {
            this.putQueryParameter("ServicePhone", servicePhone);
            this.servicePhone = servicePhone;
            return this;
        }

        /**
         * <p>The URL of the terms of service. Must start with <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://www.example.com/terms">https://www.example.com/terms</a></p>
         */
        public Builder serviceTerms(String serviceTerms) {
            this.putQueryParameter("ServiceTerms", serviceTerms);
            this.serviceTerms = serviceTerms;
            return this;
        }

        /**
         * <p>The URL of the service website. Must start with <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://www.example.com">https://www.example.com</a></p>
         */
        public Builder serviceWebsite(String serviceWebsite) {
            this.putQueryParameter("ServiceWebsite", serviceWebsite);
            this.serviceWebsite = serviceWebsite;
            return this;
        }

        /**
         * <p>The signature name. Must be an existing, available SMS signature.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud</p>
         */
        public Builder signName(String signName) {
            this.putQueryParameter("SignName", signName);
            this.signName = signName;
            return this;
        }

        @Override
        public UpgradeToRCSSignatureRequest build() {
            return new UpgradeToRCSSignatureRequest(this);
        } 

    } 

}
