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
 * {@link CreateDataConnectorRequest} extends {@link RequestModel}
 *
 * <p>CreateDataConnectorRequest</p>
 */
public class CreateDataConnectorRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AuthConfigId")
    private String authConfigId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AuthConfigProduct")
    private String authConfigProduct;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AuthConfigVendor")
    private String authConfigVendor;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DataConnectorConfig")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dataConnectorConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DataConnectorStatus")
    private String dataConnectorStatus;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DataConnectorType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dataConnectorType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DestDataSourceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String destDataSourceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LogProjectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String logProjectName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LogRegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String logRegionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LogStoreName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String logStoreName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RoleFor")
    private Long roleFor;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SrcDataType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String srcDataType;

    private CreateDataConnectorRequest(Builder builder) {
        super(builder);
        this.authConfigId = builder.authConfigId;
        this.authConfigProduct = builder.authConfigProduct;
        this.authConfigVendor = builder.authConfigVendor;
        this.dataConnectorConfig = builder.dataConnectorConfig;
        this.dataConnectorStatus = builder.dataConnectorStatus;
        this.dataConnectorType = builder.dataConnectorType;
        this.destDataSourceId = builder.destDataSourceId;
        this.lang = builder.lang;
        this.logProjectName = builder.logProjectName;
        this.logRegionId = builder.logRegionId;
        this.logStoreName = builder.logStoreName;
        this.regionId = builder.regionId;
        this.roleFor = builder.roleFor;
        this.srcDataType = builder.srcDataType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDataConnectorRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return authConfigId
     */
    public String getAuthConfigId() {
        return this.authConfigId;
    }

    /**
     * @return authConfigProduct
     */
    public String getAuthConfigProduct() {
        return this.authConfigProduct;
    }

    /**
     * @return authConfigVendor
     */
    public String getAuthConfigVendor() {
        return this.authConfigVendor;
    }

    /**
     * @return dataConnectorConfig
     */
    public String getDataConnectorConfig() {
        return this.dataConnectorConfig;
    }

    /**
     * @return dataConnectorStatus
     */
    public String getDataConnectorStatus() {
        return this.dataConnectorStatus;
    }

    /**
     * @return dataConnectorType
     */
    public String getDataConnectorType() {
        return this.dataConnectorType;
    }

    /**
     * @return destDataSourceId
     */
    public String getDestDataSourceId() {
        return this.destDataSourceId;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return logProjectName
     */
    public String getLogProjectName() {
        return this.logProjectName;
    }

    /**
     * @return logRegionId
     */
    public String getLogRegionId() {
        return this.logRegionId;
    }

    /**
     * @return logStoreName
     */
    public String getLogStoreName() {
        return this.logStoreName;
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

    /**
     * @return srcDataType
     */
    public String getSrcDataType() {
        return this.srcDataType;
    }

    public static final class Builder extends Request.Builder<CreateDataConnectorRequest, Builder> {
        private String authConfigId; 
        private String authConfigProduct; 
        private String authConfigVendor; 
        private String dataConnectorConfig; 
        private String dataConnectorStatus; 
        private String dataConnectorType; 
        private String destDataSourceId; 
        private String lang; 
        private String logProjectName; 
        private String logRegionId; 
        private String logStoreName; 
        private String regionId; 
        private Long roleFor; 
        private String srcDataType; 

        private Builder() {
            super();
        } 

        private Builder(CreateDataConnectorRequest request) {
            super(request);
            this.authConfigId = request.authConfigId;
            this.authConfigProduct = request.authConfigProduct;
            this.authConfigVendor = request.authConfigVendor;
            this.dataConnectorConfig = request.dataConnectorConfig;
            this.dataConnectorStatus = request.dataConnectorStatus;
            this.dataConnectorType = request.dataConnectorType;
            this.destDataSourceId = request.destDataSourceId;
            this.lang = request.lang;
            this.logProjectName = request.logProjectName;
            this.logRegionId = request.logRegionId;
            this.logStoreName = request.logStoreName;
            this.regionId = request.regionId;
            this.roleFor = request.roleFor;
            this.srcDataType = request.srcDataType;
        } 

        /**
         * <p>The ID of the configuration item for the Kafka or S3 instance connected to the data connector in the multi-cloud configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>kafkaconsumer-ap-guangzhou.cls.tencentyun.com:9095_xxxxx</p>
         */
        public Builder authConfigId(String authConfigId) {
            this.putBodyParameter("AuthConfigId", authConfigId);
            this.authConfigId = authConfigId;
            return this;
        }

        /**
         * <p>The cloud service to which the authentication configuration belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>salesForceRestAPI</p>
         */
        public Builder authConfigProduct(String authConfigProduct) {
            this.putBodyParameter("AuthConfigProduct", authConfigProduct);
            this.authConfigProduct = authConfigProduct;
            return this;
        }

        /**
         * <p>The name of the authentication vendor.</p>
         * 
         * <strong>example:</strong>
         * <p>SALESFORCE</p>
         */
        public Builder authConfigVendor(String authConfigVendor) {
            this.putBodyParameter("AuthConfigVendor", authConfigVendor);
            this.authConfigVendor = authConfigVendor;
            return this;
        }

        /**
         * <p>The configuration information of the data connector.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;{&quot;endpoint&quot;:&quot;kafkaconsumer-ap-guangzhou.cls.tencentyun.com:9095&quot;,&quot;topics&quot;:&quot;topic1&quot;,&quot;valueType&quot;:&quot;json&quot;}&quot;</p>
         */
        public Builder dataConnectorConfig(String dataConnectorConfig) {
            this.putBodyParameter("DataConnectorConfig", dataConnectorConfig);
            this.dataConnectorConfig = dataConnectorConfig;
            return this;
        }

        /**
         * <p>The enabling status. Valid values:</p>
         * <ul>
         * <li>&quot;enabled&quot;</li>
         * <li>&quot;disabled&quot;</li>
         * </ul>
         * <p>Default value: &quot;enabled&quot;.</p>
         * 
         * <strong>example:</strong>
         * <p>enabled</p>
         */
        public Builder dataConnectorStatus(String dataConnectorStatus) {
            this.putBodyParameter("DataConnectorStatus", dataConnectorStatus);
            this.dataConnectorStatus = dataConnectorStatus;
            return this;
        }

        /**
         * <p>The type of the data connector. Valid values:
         * ● &quot;oss&quot;
         * ● &quot;s3&quot;
         * ● &quot;kafka&quot;</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>kafka</p>
         */
        public Builder dataConnectorType(String dataConnectorType) {
            this.putBodyParameter("DataConnectorType", dataConnectorType);
            this.dataConnectorType = dataConnectorType;
            return this;
        }

        /**
         * <p>The ID of the destination data source.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ds-0007ct2j06dmp3e87y2p</p>
         */
        public Builder destDataSourceId(String destDataSourceId) {
            this.putBodyParameter("DestDataSourceId", destDataSourceId);
            this.destDataSourceId = destDataSourceId;
            return this;
        }

        /**
         * <p>The language of the response message. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong> (default): Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putBodyParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The project of the destination data source.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>aliyun-cloudsiem-data-173326*******-cn-hangzhou</p>
         */
        public Builder logProjectName(String logProjectName) {
            this.putBodyParameter("LogProjectName", logProjectName);
            this.logProjectName = logProjectName;
            return this;
        }

        /**
         * <p>The region of the destination data source.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder logRegionId(String logRegionId) {
            this.putBodyParameter("LogRegionId", logRegionId);
            this.logRegionId = logRegionId;
            return this;
        }

        /**
         * <p>The Logstore of the destination data source.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-rds-sqlaudit</p>
         */
        public Builder logStoreName(String logStoreName) {
            this.putBodyParameter("LogStoreName", logStoreName);
            this.logStoreName = logStoreName;
            return this;
        }

        /**
         * <p>The region where the data management center of Threat Analysis is located. You must select the region of the management center based on the region where your assets are located. Valid values:</p>
         * <ul>
         * <li>cn-hangzhou: The assets are located in the Chinese mainland.</li>
         * <li>ap-southeast-1: The assets are located outside the Chinese mainland.</li>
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

        /**
         * <p>The type of the source data source. Examples:</p>
         * <ul>
         * <li>&quot;oss&quot;</li>
         * <li>&quot;kafka&quot;</li>
         * <li>&quot;s3&quot;</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>oss</p>
         */
        public Builder srcDataType(String srcDataType) {
            this.putBodyParameter("SrcDataType", srcDataType);
            this.srcDataType = srcDataType;
            return this;
        }

        @Override
        public CreateDataConnectorRequest build() {
            return new CreateDataConnectorRequest(this);
        } 

    } 

}
