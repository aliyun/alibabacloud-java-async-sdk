// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link SubmitImageGenerationTaskForPartnerRequest} extends {@link RequestModel}
 *
 * <p>SubmitImageGenerationTaskForPartnerRequest</p>
 */
public class SubmitImageGenerationTaskForPartnerRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Items")
    @com.aliyun.core.annotation.Validation(required = true)
    private String items;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Measure")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean measure;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SiteId")
    private String siteId;

    private SubmitImageGenerationTaskForPartnerRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.clientToken = builder.clientToken;
        this.items = builder.items;
        this.measure = builder.measure;
        this.siteId = builder.siteId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitImageGenerationTaskForPartnerRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return items
     */
    public String getItems() {
        return this.items;
    }

    /**
     * @return measure
     */
    public Boolean getMeasure() {
        return this.measure;
    }

    /**
     * @return siteId
     */
    public String getSiteId() {
        return this.siteId;
    }

    public static final class Builder extends Request.Builder<SubmitImageGenerationTaskForPartnerRequest, Builder> {
        private String regionId; 
        private String clientToken; 
        private String items; 
        private Boolean measure; 
        private String siteId; 

        private Builder() {
            super();
        } 

        private Builder(SubmitImageGenerationTaskForPartnerRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.clientToken = request.clientToken;
            this.items = request.items;
            this.measure = request.measure;
            this.siteId = request.siteId;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>partner-image-request-0001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;prompt&quot;:&quot;A bright cafe interior with wooden tables&quot;,&quot;size&quot;:&quot;2048*1536&quot;}]</p>
         */
        public Builder items(String items) {
            this.putQueryParameter("Items", items);
            this.items = items;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder measure(Boolean measure) {
            this.putQueryParameter("Measure", measure);
            this.measure = measure;
            return this;
        }

        /**
         * SiteId.
         */
        public Builder siteId(String siteId) {
            this.putQueryParameter("SiteId", siteId);
            this.siteId = siteId;
            return this;
        }

        @Override
        public SubmitImageGenerationTaskForPartnerRequest build() {
            return new SubmitImageGenerationTaskForPartnerRequest(this);
        } 

    } 

}
