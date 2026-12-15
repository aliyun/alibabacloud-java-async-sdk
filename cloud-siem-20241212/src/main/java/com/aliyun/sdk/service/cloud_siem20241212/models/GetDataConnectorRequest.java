// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloud_siem20241212.models;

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
 * {@link GetDataConnectorRequest} extends {@link RequestModel}
 *
 * <p>GetDataConnectorRequest</p>
 */
public class GetDataConnectorRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DataConnectorId")
    private String dataConnectorId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DataConnectorName")
    private String dataConnectorName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RoleFor")
    private Long roleFor;

    private GetDataConnectorRequest(Builder builder) {
        super(builder);
        this.dataConnectorId = builder.dataConnectorId;
        this.dataConnectorName = builder.dataConnectorName;
        this.lang = builder.lang;
        this.regionId = builder.regionId;
        this.roleFor = builder.roleFor;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDataConnectorRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dataConnectorId
     */
    public String getDataConnectorId() {
        return this.dataConnectorId;
    }

    /**
     * @return dataConnectorName
     */
    public String getDataConnectorName() {
        return this.dataConnectorName;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return roleFor
     */
    public Long getRoleFor() {
        return this.roleFor;
    }

    public static final class Builder extends Request.Builder<GetDataConnectorRequest, Builder> {
        private String dataConnectorId; 
        private String dataConnectorName; 
        private String lang; 
        private String regionId; 
        private Long roleFor; 

        private Builder() {
            super();
        } 

        private Builder(GetDataConnectorRequest request) {
            super(request);
            this.dataConnectorId = request.dataConnectorId;
            this.dataConnectorName = request.dataConnectorName;
            this.lang = request.lang;
            this.regionId = request.regionId;
            this.roleFor = request.roleFor;
        } 

        /**
         * <p>The ID of the data connector.</p>
         * 
         * <strong>example:</strong>
         * <p>dc-d77aa32c703070bf707157bccbc115f1</p>
         */
        public Builder dataConnectorId(String dataConnectorId) {
            this.putBodyParameter("DataConnectorId", dataConnectorId);
            this.dataConnectorId = dataConnectorId;
            return this;
        }

        /**
         * <p>The name of the data connector.</p>
         * 
         * <strong>example:</strong>
         * <p>SAS-CTDR-2026070210****</p>
         */
        public Builder dataConnectorName(String dataConnectorName) {
            this.putBodyParameter("DataConnectorName", dataConnectorName);
            this.dataConnectorName = dataConnectorName;
            return this;
        }

        /**
         * <p>The language of the returned message. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong> (default): Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        public Builder lang(String lang) {
            this.putBodyParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The region where the data management center for threat analysis is located. Select the region of the management center based on the region where your assets are located. Valid values:</p>
         * <ul>
         * <li>cn-hangzhou: Select this value if your assets are located in the Chinese mainland or Hong Kong (China).</li>
         * <li>ap-southeast-1: Select this value if your assets are located outside China.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putBodyParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the user whose perspective the administrator switches to.</p>
         * 
         * <strong>example:</strong>
         * <p>113091674488****</p>
         */
        public Builder roleFor(Long roleFor) {
            this.putBodyParameter("RoleFor", roleFor);
            this.roleFor = roleFor;
            return this;
        }

        @Override
        public GetDataConnectorRequest build() {
            return new GetDataConnectorRequest(this);
        } 

    } 

}
