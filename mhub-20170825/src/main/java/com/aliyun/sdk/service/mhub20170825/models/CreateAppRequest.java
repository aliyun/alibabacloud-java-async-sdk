// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mhub20170825.models;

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
 * {@link CreateAppRequest} extends {@link RequestModel}
 *
 * <p>CreateAppRequest</p>
 */
public class CreateAppRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BundleId")
    private String bundleId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ComplianceConfirmed")
    private Boolean complianceConfirmed;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataRegion")
    private String dataRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EncodedIcon")
    private String encodedIcon;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IndustryId")
    private String industryId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PackageName")
    private String packageName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProductId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String productId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    private Integer type;

    private CreateAppRequest(Builder builder) {
        super(builder);
        this.bundleId = builder.bundleId;
        this.complianceConfirmed = builder.complianceConfirmed;
        this.dataRegion = builder.dataRegion;
        this.encodedIcon = builder.encodedIcon;
        this.industryId = builder.industryId;
        this.name = builder.name;
        this.packageName = builder.packageName;
        this.productId = builder.productId;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAppRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bundleId
     */
    public String getBundleId() {
        return this.bundleId;
    }

    /**
     * @return complianceConfirmed
     */
    public Boolean getComplianceConfirmed() {
        return this.complianceConfirmed;
    }

    /**
     * @return dataRegion
     */
    public String getDataRegion() {
        return this.dataRegion;
    }

    /**
     * @return encodedIcon
     */
    public String getEncodedIcon() {
        return this.encodedIcon;
    }

    /**
     * @return industryId
     */
    public String getIndustryId() {
        return this.industryId;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return packageName
     */
    public String getPackageName() {
        return this.packageName;
    }

    /**
     * @return productId
     */
    public String getProductId() {
        return this.productId;
    }

    /**
     * @return type
     */
    public Integer getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<CreateAppRequest, Builder> {
        private String bundleId; 
        private Boolean complianceConfirmed; 
        private String dataRegion; 
        private String encodedIcon; 
        private String industryId; 
        private String name; 
        private String packageName; 
        private String productId; 
        private Integer type; 

        private Builder() {
            super();
        } 

        private Builder(CreateAppRequest request) {
            super(request);
            this.bundleId = request.bundleId;
            this.complianceConfirmed = request.complianceConfirmed;
            this.dataRegion = request.dataRegion;
            this.encodedIcon = request.encodedIcon;
            this.industryId = request.industryId;
            this.name = request.name;
            this.packageName = request.packageName;
            this.productId = request.productId;
            this.type = request.type;
        } 

        /**
         * <p>The bundle ID of the iOS application. This parameter is required when you create an iOS application.</p>
         * 
         * <strong>example:</strong>
         * <p>com.test.ios</p>
         */
        public Builder bundleId(String bundleId) {
            this.putQueryParameter("BundleId", bundleId);
            this.bundleId = bundleId;
            return this;
        }

        /**
         * <p>Specifies whether the cross-border compliance prompt is confirmed. You must set this parameter to true when you create an application in a non-cn region.</p>
         */
        public Builder complianceConfirmed(Boolean complianceConfirmed) {
            this.putQueryParameter("ComplianceConfirmed", complianceConfirmed);
            this.complianceConfirmed = complianceConfirmed;
            return this;
        }

        /**
         * <p>The data region of the application, such as cn (China) or sg (Singapore). If this parameter is omitted or left empty, a null value is passed to the base service, which processes the request based on the site.</p>
         * 
         * <strong>example:</strong>
         * <p>cn</p>
         */
        public Builder dataRegion(String dataRegion) {
            this.putQueryParameter("DataRegion", dataRegion);
            this.dataRegion = dataRegion;
            return this;
        }

        /**
         * <p>The Base64-encoded string of the image.</p>
         * 
         * <strong>example:</strong>
         * <p>Base64-encoded image string</p>
         */
        public Builder encodedIcon(String encodedIcon) {
            this.putQueryParameter("EncodedIcon", encodedIcon);
            this.encodedIcon = encodedIcon;
            return this;
        }

        /**
         * <p>The ID of the industry to which the application belongs. Valid values:
         *     - 0: Social networking
         *     - 1: Photo and video
         *     - 2: Productivity
         *     - 3: Lifestyle
         *     - 4: Food and drink
         *     - 5: Utilities
         *     - 6: Entertainment
         *     - 7: Games
         *     - 8: Kids
         *     - 9: Education
         *     - 10: News and magazines
         *     - 11: Health and fitness
         *     - 12: Travel
         *     - 13: Music
         *     - 14: Sports
         *     - 15: Business
         *     - 16: News
         *     - 17: Finance
         *     - 18: Reference
         *     - 19: Navigation
         *     - 20: Medical
         *     - 21: Books
         *     - 22: Weather
         *     - 23: Smart IoT</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder industryId(String industryId) {
            this.putQueryParameter("IndustryId", industryId);
            this.industryId = industryId;
            return this;
        }

        /**
         * <p>The name of the application. The name can be up to 26 characters in length and cannot contain special characters other than underscores (_).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>My application</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The package name of the Android application. This parameter is required when you create an Android application.</p>
         * 
         * <strong>example:</strong>
         * <p>com.test.android</p>
         */
        public Builder packageName(String packageName) {
            this.putQueryParameter("PackageName", packageName);
            this.packageName = packageName;
            return this;
        }

        /**
         * <p>The ID of the workspace to which the application belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        public Builder productId(String productId) {
            this.putQueryParameter("ProductId", productId);
            this.productId = productId;
            return this;
        }

        /**
         * <p>The type of the application. Valid values:
         *     - 1: iOS
         *     - 2: Android
         *     - 8: Mobi web
         *     - 9: Mobi mobile</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder type(Integer type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        @Override
        public CreateAppRequest build() {
            return new CreateAppRequest(this);
        } 

    } 

}
