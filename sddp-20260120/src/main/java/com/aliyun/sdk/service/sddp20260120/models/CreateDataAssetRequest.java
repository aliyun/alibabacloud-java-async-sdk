// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sddp20260120.models;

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
 * {@link CreateDataAssetRequest} extends {@link RequestModel}
 *
 * <p>CreateDataAssetRequest</p>
 */
public class CreateDataAssetRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataAssetList")
    private java.util.List<DataAssetList> dataAssetList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    private CreateDataAssetRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.dataAssetList = builder.dataAssetList;
        this.lang = builder.lang;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDataAssetRequest create() {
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
     * @return dataAssetList
     */
    public java.util.List<DataAssetList> getDataAssetList() {
        return this.dataAssetList;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    public static final class Builder extends Request.Builder<CreateDataAssetRequest, Builder> {
        private String regionId; 
        private java.util.List<DataAssetList> dataAssetList; 
        private String lang; 

        private Builder() {
            super();
        } 

        private Builder(CreateDataAssetRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.dataAssetList = request.dataAssetList;
            this.lang = request.lang;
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
         * <p>The list of data assets to be authorized. The list must contain at least one item. Each item must provide <code>InstanceId</code> and specify the asset type by using <code>ProductCode</code> or <code>ProductId</code>.</p>
         */
        public Builder dataAssetList(java.util.List<DataAssetList> dataAssetList) {
            String dataAssetListShrink = shrink(dataAssetList, "DataAssetList", "json");
            this.putQueryParameter("DataAssetList", dataAssetListShrink);
            this.dataAssetList = dataAssetList;
            return this;
        }

        /**
         * <p>The language code used in the request. Example for Simplified Chinese: <code>zh_cn</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>zh_cn</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        @Override
        public CreateDataAssetRequest build() {
            return new CreateDataAssetRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateDataAssetRequest} extends {@link TeaModel}
     *
     * <p>CreateDataAssetRequest</p>
     */
    public static class DataAssetList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AuditStatus")
        private String auditStatus;

        @com.aliyun.core.annotation.NameInMap("ConfigRiskStatus")
        private String configRiskStatus;

        @com.aliyun.core.annotation.NameInMap("DbNames")
        private String dbNames;

        @com.aliyun.core.annotation.NameInMap("DdrStatus")
        private String ddrStatus;

        @com.aliyun.core.annotation.NameInMap("EngineType")
        private String engineType;

        @com.aliyun.core.annotation.NameInMap("IdentifyStatus")
        private String identifyStatus;

        @com.aliyun.core.annotation.NameInMap("IncrementDbAutoAuth")
        private Boolean incrementDbAutoAuth;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("InstantlyScan")
        private Boolean instantlyScan;

        @com.aliyun.core.annotation.NameInMap("Password")
        private String password;

        @com.aliyun.core.annotation.NameInMap("Port")
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("ProductCode")
        private String productCode;

        @com.aliyun.core.annotation.NameInMap("ProductId")
        private Long productId;

        @com.aliyun.core.annotation.NameInMap("UserName")
        private String userName;

        private DataAssetList(Builder builder) {
            this.auditStatus = builder.auditStatus;
            this.configRiskStatus = builder.configRiskStatus;
            this.dbNames = builder.dbNames;
            this.ddrStatus = builder.ddrStatus;
            this.engineType = builder.engineType;
            this.identifyStatus = builder.identifyStatus;
            this.incrementDbAutoAuth = builder.incrementDbAutoAuth;
            this.instanceId = builder.instanceId;
            this.instantlyScan = builder.instantlyScan;
            this.password = builder.password;
            this.port = builder.port;
            this.productCode = builder.productCode;
            this.productId = builder.productId;
            this.userName = builder.userName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataAssetList create() {
            return builder().build();
        }

        /**
         * @return auditStatus
         */
        public String getAuditStatus() {
            return this.auditStatus;
        }

        /**
         * @return configRiskStatus
         */
        public String getConfigRiskStatus() {
            return this.configRiskStatus;
        }

        /**
         * @return dbNames
         */
        public String getDbNames() {
            return this.dbNames;
        }

        /**
         * @return ddrStatus
         */
        public String getDdrStatus() {
            return this.ddrStatus;
        }

        /**
         * @return engineType
         */
        public String getEngineType() {
            return this.engineType;
        }

        /**
         * @return identifyStatus
         */
        public String getIdentifyStatus() {
            return this.identifyStatus;
        }

        /**
         * @return incrementDbAutoAuth
         */
        public Boolean getIncrementDbAutoAuth() {
            return this.incrementDbAutoAuth;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return instantlyScan
         */
        public Boolean getInstantlyScan() {
            return this.instantlyScan;
        }

        /**
         * @return password
         */
        public String getPassword() {
            return this.password;
        }

        /**
         * @return port
         */
        public Integer getPort() {
            return this.port;
        }

        /**
         * @return productCode
         */
        public String getProductCode() {
            return this.productCode;
        }

        /**
         * @return productId
         */
        public Long getProductId() {
            return this.productId;
        }

        /**
         * @return userName
         */
        public String getUserName() {
            return this.userName;
        }

        public static final class Builder {
            private String auditStatus; 
            private String configRiskStatus; 
            private String dbNames; 
            private String ddrStatus; 
            private String engineType; 
            private String identifyStatus; 
            private Boolean incrementDbAutoAuth; 
            private String instanceId; 
            private Boolean instantlyScan; 
            private String password; 
            private Integer port; 
            private String productCode; 
            private Long productId; 
            private String userName; 

            private Builder() {
            } 

            private Builder(DataAssetList model) {
                this.auditStatus = model.auditStatus;
                this.configRiskStatus = model.configRiskStatus;
                this.dbNames = model.dbNames;
                this.ddrStatus = model.ddrStatus;
                this.engineType = model.engineType;
                this.identifyStatus = model.identifyStatus;
                this.incrementDbAutoAuth = model.incrementDbAutoAuth;
                this.instanceId = model.instanceId;
                this.instantlyScan = model.instantlyScan;
                this.password = model.password;
                this.port = model.port;
                this.productCode = model.productCode;
                this.productId = model.productId;
                this.userName = model.userName;
            } 

            /**
             * <p>Specifies whether to enable data auditing. This parameter applies only to assets that support data auditing. Valid values:</p>
             * <ul>
             * <li><code>Enable</code>: enables data auditing.</li>
             * <li><code>Disable</code>: disables data auditing.</li>
             * </ul>
             * <p>Omit this field if you do not need to configure this feature.</p>
             * 
             * <strong>example:</strong>
             * <p>Enable</p>
             */
            public Builder auditStatus(String auditStatus) {
                this.auditStatus = auditStatus;
                return this;
            }

            /**
             * <p>Specifies whether to enable configuration risk detection. This parameter applies only to assets that support configuration risk detection. Valid values:</p>
             * <ul>
             * <li><code>Enable</code>: enables configuration risk detection.</li>
             * <li><code>Disable</code>: disables configuration risk detection.</li>
             * </ul>
             * <p>Omit this field if you do not need to configure this feature.</p>
             * 
             * <strong>example:</strong>
             * <p>Enable</p>
             */
            public Builder configRiskStatus(String configRiskStatus) {
                this.configRiskStatus = configRiskStatus;
                return this;
            }

            /**
             * <p>The names of the databases involved in this authorization. Separate multiple names with commas (,). This parameter is required when you enable sensitive data detection for assets that require manual database specification.</p>
             * 
             * <strong>example:</strong>
             * <p>sales,inventory</p>
             */
            public Builder dbNames(String dbNames) {
                this.dbNames = dbNames;
                return this;
            }

            /**
             * <p>Specifies whether to enable data detection and response (DDR). This parameter applies only to assets that support DDR. Valid values:</p>
             * <ul>
             * <li><code>Enable</code>: enables data detection and response.</li>
             * <li><code>Disable</code>: disables data detection and response.</li>
             * </ul>
             * <p>Omit this field if you do not need to configure this feature.</p>
             * 
             * <strong>example:</strong>
             * <p>Enable</p>
             */
            public Builder ddrStatus(String ddrStatus) {
                this.ddrStatus = ddrStatus;
                return this;
            }

            /**
             * <p>The engine type of the destination database.</p>
             * <ul>
             * <li>For a self-managed database on ECS (<code>ProductCode=SelfDB</code> or <code>ProductId=6</code>), specify both <code>EngineType</code> and <code>Port</code> when you grant authorization for the database. For self-managed database detection, you can specify <code>MySQL</code>, <code>SQLServer</code>, <code>PostgreSQL</code>, or <code>Oracle</code> based on the actual engine.</li>
             * <li>For an ApsaraDB instance, this parameter can be omitted if the engine type is included in the synchronized instance metadata. If you manually enable sensitive data detection and the engine type cannot be obtained from the asset metadata, specify the actual engine, such as <code>MongoDB</code>.</li>
             * <li>For assets such as OSS that do not require database connections, this parameter is not required.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>MySQL</p>
             */
            public Builder engineType(String engineType) {
                this.engineType = engineType;
                return this;
            }

            /**
             * <p>Specifies whether to enable sensitive data detection. Valid values:</p>
             * <ul>
             * <li><code>Enable</code>: enables sensitive data detection.</li>
             * <li><code>Disable</code>: disables sensitive data detection.</li>
             * </ul>
             * <p>Omit this field if you do not need to configure this feature.</p>
             * 
             * <strong>example:</strong>
             * <p>Enable</p>
             */
            public Builder identifyStatus(String identifyStatus) {
                this.identifyStatus = identifyStatus;
                return this;
            }

            /**
             * <p>Specifies whether to automatically enable sensitive data detection for databases that are subsequently added to the instance. This parameter applies only to database instances that support automatic authorization. Valid values:</p>
             * <ul>
             * <li><code>true</code>: automatically authorizes newly added databases.</li>
             * <li><code>false</code>: disables automatic authorization for newly added databases.</li>
             * </ul>
             */
            public Builder incrementDbAutoAuth(Boolean incrementDbAutoAuth) {
                this.incrementDbAutoAuth = incrementDbAutoAuth;
                return this;
            }

            /**
             * <p>The identifier of the asset in the source product. This parameter is required. For example, specify the bucket name for OSS, the project name for MaxCompute, and the instance ID for RDS.</p>
             * 
             * <strong>example:</strong>
             * <p>example-dsc-bucket</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>Specifies whether to initiate a scan immediately after sensitive data detection is enabled. Valid values:</p>
             * <ul>
             * <li><code>true</code>: initiates a scan immediately.</li>
             * <li><code>false</code>: does not initiate an immediate scan for this authorization.</li>
             * </ul>
             */
            public Builder instantlyScan(Boolean instantlyScan) {
                this.instantlyScan = instantlyScan;
                return this;
            }

            /**
             * <p>The password of the database account used when you manually authorize sensitive data detection. This parameter is usually specified together with <code>UserName</code>. This parameter can be omitted if existing authorization credentials meet the reuse conditions. The example value is fictitious.</p>
             * 
             * <strong>example:</strong>
             * <p>Example-DbPassword-2026!</p>
             */
            public Builder password(String password) {
                this.password = password;
                return this;
            }

            /**
             * <p>The actual listening port of the destination database.</p>
             * <ul>
             * <li>For a self-managed database on ECS (<code>ProductCode=SelfDB</code> or <code>ProductId=6</code>), specify both <code>Port</code> and <code>EngineType</code> to locate the destination database under the instance when you grant authorization for the database. For example, if MySQL listens on port <code>3306</code>, specify <code>3306</code>.</li>
             * <li>For an ApsaraDB instance, this parameter can be omitted if the port is included in the synchronized instance metadata. If you manually enable sensitive data detection and synchronization has not been performed for the specified database or the service cannot obtain the port, you must specify the actual port. For OceanBase, the connection port is obtained by tenant and can be omitted.</li>
             * <li>For assets such as OSS that do not require database connections, this parameter is not required.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>3306</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The code of the product to which the data asset belongs. This parameter is required if <code>ProductId</code> is not specified. Common valid values include <code>ODPS</code> (MaxCompute), <code>OSS</code>, <code>ADS</code> (AnalyticDB for MySQL), <code>OTS</code> (Tablestore), <code>RDS</code>, <code>SelfDB</code> (self-managed database on ECS), <code>DRDS</code> (PolarDB-X), <code>POLARDB</code>, <code>GPDB</code> (AnalyticDB for PostgreSQL), <code>OB</code> (OceanBase), <code>MongoDB</code>, <code>Redis</code>, <code>PolarDBX2</code> (PolarDB-X 2.0), <code>SLS</code>, <code>CPFS</code>, <code>Lindorm</code>, and <code>NAS</code>. The features that can be enabled depend on the asset type.</p>
             * 
             * <strong>example:</strong>
             * <p>OSS</p>
             */
            public Builder productCode(String productCode) {
                this.productCode = productCode;
                return this;
            }

            /**
             * <p>The numeric ID of the product to which the data asset belongs. If both <code>ProductCode</code> and <code>ProductId</code> are specified, <code>ProductId</code> takes precedence. Common valid values and their mappings are as follows:</p>
             * <ul>
             * <li><code>1</code> (<code>ODPS</code>), <code>2</code> (<code>OSS</code>), <code>3</code> (<code>ADS</code>), <code>4</code> (<code>OTS</code>), <code>5</code> (<code>RDS</code>), and <code>6</code> (<code>SelfDB</code>).</li>
             * <li><code>7</code> (<code>DRDS</code>), <code>8</code> (<code>POLARDB</code>), <code>9</code> (<code>GPDB</code>), <code>10</code> (<code>OB</code>), and <code>11</code> (<code>MongoDB</code>).</li>
             * <li><code>25</code> (<code>Redis</code>), <code>27</code> (<code>PolarDBX2</code>), <code>28</code> (<code>SLS</code>), <code>29</code> (<code>CPFS</code>), <code>30</code> (<code>Lindorm</code>), and <code>32</code> (<code>NAS</code>).</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder productId(Long productId) {
                this.productId = productId;
                return this;
            }

            /**
             * <p>The database account used when you manually authorize sensitive data detection. This parameter is usually specified together with <code>Password</code>. This parameter can be omitted for assets that support one-click authorization and use automatic connections.</p>
             * 
             * <strong>example:</strong>
             * <p>dsc_reader</p>
             */
            public Builder userName(String userName) {
                this.userName = userName;
                return this;
            }

            public DataAssetList build() {
                return new DataAssetList(this);
            } 

        } 

    }
}
