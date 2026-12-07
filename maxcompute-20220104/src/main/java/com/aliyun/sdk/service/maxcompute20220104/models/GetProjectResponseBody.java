// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetProjectResponseBody} extends {@link TeaModel}
 *
 * <p>GetProjectResponseBody</p>
 */
public class GetProjectResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetProjectResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetProjectResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return httpCode
     */
    public Integer getHttpCode() {
        return this.httpCode;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMsg; 
        private Integer httpCode; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetProjectResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The response result.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>OBJECT_NOT_EXIST</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>This object does not exist.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * <ul>
         * <li>1xx: Informational response. The request was received and is being processed.</li>
         * <li>2xx: Success. The request action was successfully received, understood, and accepted by the server.</li>
         * <li>3xx: Redirection. The request was redirected, and further action is required to complete it.</li>
         * <li>4xx: Client error. The request contains invalid parameters or bad syntax, or the specific request conditions cannot be met.</li>
         * <li>5xx: Server error. The server failed to fulfill the request due to other reasons.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0b87b7b316643495896551555e855b</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetProjectResponseBody build() {
            return new GetProjectResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetProjectResponseBody</p>
     */
    public static class IpWhiteList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ipList")
        private String ipList;

        @com.aliyun.core.annotation.NameInMap("pvlIdList")
        private String pvlIdList;

        @com.aliyun.core.annotation.NameInMap("vpcIpList")
        private String vpcIpList;

        private IpWhiteList(Builder builder) {
            this.ipList = builder.ipList;
            this.pvlIdList = builder.pvlIdList;
            this.vpcIpList = builder.vpcIpList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IpWhiteList create() {
            return builder().build();
        }

        /**
         * @return ipList
         */
        public String getIpList() {
            return this.ipList;
        }

        /**
         * @return pvlIdList
         */
        public String getPvlIdList() {
            return this.pvlIdList;
        }

        /**
         * @return vpcIpList
         */
        public String getVpcIpList() {
            return this.vpcIpList;
        }

        public static final class Builder {
            private String ipList; 
            private String pvlIdList; 
            private String vpcIpList; 

            private Builder() {
            } 

            private Builder(IpWhiteList model) {
                this.ipList = model.ipList;
                this.pvlIdList = model.pvlIdList;
                this.vpcIpList = model.vpcIpList;
            } 

            /**
             * <p>The IP address whitelist for the Internet and Alibaba Cloud service interconnection network.</p>
             * <blockquote>
             * <p>If only the IP address whitelist for the Internet and Alibaba Cloud service interconnection network is configured, access over the Internet and Alibaba Cloud service interconnection network is restricted by the configuration, and all access over VPCs is denied.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>10.88.111.3</p>
             */
            public Builder ipList(String ipList) {
                this.ipList = ipList;
                return this;
            }

            /**
             * <p>The list of PrivateLink endpoint IDs that are allowed to access the project. Separate multiple IDs with commas.</p>
             * 
             * <strong>example:</strong>
             * <p>ep-example1,ep-example2</p>
             */
            public Builder pvlIdList(String pvlIdList) {
                this.pvlIdList = pvlIdList;
                return this;
            }

            /**
             * <p>The IP address whitelist for VPCs.</p>
             * <blockquote>
             * <p>If only the IP address whitelist for VPCs is configured, access over VPCs is restricted by the configuration, and all access over the Internet and Alibaba Cloud service interconnection network is denied.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>10.88.111.3</p>
             */
            public Builder vpcIpList(String vpcIpList) {
                this.vpcIpList = vpcIpList;
                return this;
            }

            public IpWhiteList build() {
                return new IpWhiteList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetProjectResponseBody</p>
     */
    public static class Encryption extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("algorithm")
        private String algorithm;

        @com.aliyun.core.annotation.NameInMap("enable")
        private Boolean enable;

        @com.aliyun.core.annotation.NameInMap("key")
        private String key;

        private Encryption(Builder builder) {
            this.algorithm = builder.algorithm;
            this.enable = builder.enable;
            this.key = builder.key;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Encryption create() {
            return builder().build();
        }

        /**
         * @return algorithm
         */
        public String getAlgorithm() {
            return this.algorithm;
        }

        /**
         * @return enable
         */
        public Boolean getEnable() {
            return this.enable;
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        public static final class Builder {
            private String algorithm; 
            private Boolean enable; 
            private String key; 

            private Builder() {
            } 

            private Builder(Encryption model) {
                this.algorithm = model.algorithm;
                this.enable = model.enable;
                this.key = model.key;
            } 

            /**
             * <p>The data encryption algorithm. The encryption algorithms supported by the key include AES256, AESCTR, and RC4.</p>
             * 
             * <strong>example:</strong>
             * <p>AES256</p>
             */
            public Builder algorithm(String algorithm) {
                this.algorithm = algorithm;
                return this;
            }

            /**
             * <p>Specifies whether data encryption is enabled for the project. For more information about data encryption, see
             * &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/security-and-compliance/storage-encryption">Storage encryption</a>
             * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/security-and-compliance/storage-encryption">Storage encryption</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enable(Boolean enable) {
                this.enable = enable;
                return this;
            }

            /**
             * <p>The type of the key used for data encryption. Valid values include the default key (MaxCompute Default Key) and Bring Your Own Key (BYOK). The default key is a default key created internally by MaxCompute.</p>
             * 
             * <strong>example:</strong>
             * <p>dafault</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            public Encryption build() {
                return new Encryption(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetProjectResponseBody</p>
     */
    public static class ExternalProjectProperties extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("externalCatalogId")
        private String externalCatalogId;

        @com.aliyun.core.annotation.NameInMap("foreignServerName")
        private String foreignServerName;

        @com.aliyun.core.annotation.NameInMap("foreignServerType")
        private String foreignServerType;

        @com.aliyun.core.annotation.NameInMap("isExternalCatalogBound")
        private String isExternalCatalogBound;

        @com.aliyun.core.annotation.NameInMap("tableFormat")
        private String tableFormat;

        @com.aliyun.core.annotation.NameInMap("warehouse")
        private String warehouse;

        private ExternalProjectProperties(Builder builder) {
            this.externalCatalogId = builder.externalCatalogId;
            this.foreignServerName = builder.foreignServerName;
            this.foreignServerType = builder.foreignServerType;
            this.isExternalCatalogBound = builder.isExternalCatalogBound;
            this.tableFormat = builder.tableFormat;
            this.warehouse = builder.warehouse;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExternalProjectProperties create() {
            return builder().build();
        }

        /**
         * @return externalCatalogId
         */
        public String getExternalCatalogId() {
            return this.externalCatalogId;
        }

        /**
         * @return foreignServerName
         */
        public String getForeignServerName() {
            return this.foreignServerName;
        }

        /**
         * @return foreignServerType
         */
        public String getForeignServerType() {
            return this.foreignServerType;
        }

        /**
         * @return isExternalCatalogBound
         */
        public String getIsExternalCatalogBound() {
            return this.isExternalCatalogBound;
        }

        /**
         * @return tableFormat
         */
        public String getTableFormat() {
            return this.tableFormat;
        }

        /**
         * @return warehouse
         */
        public String getWarehouse() {
            return this.warehouse;
        }

        public static final class Builder {
            private String externalCatalogId; 
            private String foreignServerName; 
            private String foreignServerType; 
            private String isExternalCatalogBound; 
            private String tableFormat; 
            private String warehouse; 

            private Builder() {
            } 

            private Builder(ExternalProjectProperties model) {
                this.externalCatalogId = model.externalCatalogId;
                this.foreignServerName = model.foreignServerName;
                this.foreignServerType = model.foreignServerType;
                this.isExternalCatalogBound = model.isExternalCatalogBound;
                this.tableFormat = model.tableFormat;
                this.warehouse = model.warehouse;
            } 

            /**
             * <p>The ID of the external data catalog.</p>
             * 
             * <strong>example:</strong>
             * <p>catalog_example</p>
             */
            public Builder externalCatalogId(String externalCatalogId) {
                this.externalCatalogId = externalCatalogId;
                return this;
            }

            /**
             * <p>The name of the external server.</p>
             * 
             * <strong>example:</strong>
             * <p>foreign_server_example</p>
             */
            public Builder foreignServerName(String foreignServerName) {
                this.foreignServerName = foreignServerName;
                return this;
            }

            /**
             * <p>The external server type.</p>
             * 
             * <strong>example:</strong>
             * <p>paimon_dlf</p>
             */
            public Builder foreignServerType(String foreignServerType) {
                this.foreignServerType = foreignServerType;
                return this;
            }

            /**
             * <p>Specifies whether the project is a &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/lake-warehouse-integrated-2-0-use-guide">Data Lakehouse 2.0</a>
             * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/lake-warehouse-integrated-2-0-use-guide">Data Lakehouse 2.0</a> external project.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isExternalCatalogBound(String isExternalCatalogBound) {
                this.isExternalCatalogBound = isExternalCatalogBound;
                return this;
            }

            /**
             * <p>The table format of the external project.</p>
             * 
             * <strong>example:</strong>
             * <p>paimon</p>
             */
            public Builder tableFormat(String tableFormat) {
                this.tableFormat = tableFormat;
                return this;
            }

            /**
             * <p>The data catalog mapped to the external project. The catalog format depends on the external server type.</p>
             * 
             * <strong>example:</strong>
             * <p>oss://example-bucket/iceberg/warehouse/</p>
             */
            public Builder warehouse(String warehouse) {
                this.warehouse = warehouse;
                return this;
            }

            public ExternalProjectProperties build() {
                return new ExternalProjectProperties(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetProjectResponseBody</p>
     */
    public static class StorageTierSize extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("longTermSize")
        private Long longTermSize;

        @com.aliyun.core.annotation.NameInMap("lowFrequencySize")
        private Long lowFrequencySize;

        @com.aliyun.core.annotation.NameInMap("standardSize")
        private Long standardSize;

        private StorageTierSize(Builder builder) {
            this.longTermSize = builder.longTermSize;
            this.lowFrequencySize = builder.lowFrequencySize;
            this.standardSize = builder.standardSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StorageTierSize create() {
            return builder().build();
        }

        /**
         * @return longTermSize
         */
        public Long getLongTermSize() {
            return this.longTermSize;
        }

        /**
         * @return lowFrequencySize
         */
        public Long getLowFrequencySize() {
            return this.lowFrequencySize;
        }

        /**
         * @return standardSize
         */
        public Long getStandardSize() {
            return this.standardSize;
        }

        public static final class Builder {
            private Long longTermSize; 
            private Long lowFrequencySize; 
            private Long standardSize; 

            private Builder() {
            } 

            private Builder(StorageTierSize model) {
                this.longTermSize = model.longTermSize;
                this.lowFrequencySize = model.lowFrequencySize;
                this.standardSize = model.standardSize;
            } 

            /**
             * <p>The long-term storage usage.</p>
             * 
             * <strong>example:</strong>
             * <p>21764917</p>
             */
            public Builder longTermSize(Long longTermSize) {
                this.longTermSize = longTermSize;
                return this;
            }

            /**
             * <p>The low-frequency storage usage.</p>
             * 
             * <strong>example:</strong>
             * <p>767693</p>
             */
            public Builder lowFrequencySize(Long lowFrequencySize) {
                this.lowFrequencySize = lowFrequencySize;
                return this;
            }

            /**
             * <p>The standard storage usage.</p>
             * 
             * <strong>example:</strong>
             * <p>27649172</p>
             */
            public Builder standardSize(Long standardSize) {
                this.standardSize = standardSize;
                return this;
            }

            public StorageTierSize build() {
                return new StorageTierSize(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetProjectResponseBody</p>
     */
    public static class StorageTierInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("projectBackupSize")
        private Long projectBackupSize;

        @com.aliyun.core.annotation.NameInMap("projectTotalSize")
        private Long projectTotalSize;

        @com.aliyun.core.annotation.NameInMap("storageTierSize")
        private StorageTierSize storageTierSize;

        private StorageTierInfo(Builder builder) {
            this.projectBackupSize = builder.projectBackupSize;
            this.projectTotalSize = builder.projectTotalSize;
            this.storageTierSize = builder.storageTierSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StorageTierInfo create() {
            return builder().build();
        }

        /**
         * @return projectBackupSize
         */
        public Long getProjectBackupSize() {
            return this.projectBackupSize;
        }

        /**
         * @return projectTotalSize
         */
        public Long getProjectTotalSize() {
            return this.projectTotalSize;
        }

        /**
         * @return storageTierSize
         */
        public StorageTierSize getStorageTierSize() {
            return this.storageTierSize;
        }

        public static final class Builder {
            private Long projectBackupSize; 
            private Long projectTotalSize; 
            private StorageTierSize storageTierSize; 

            private Builder() {
            } 

            private Builder(StorageTierInfo model) {
                this.projectBackupSize = model.projectBackupSize;
                this.projectTotalSize = model.projectTotalSize;
                this.storageTierSize = model.storageTierSize;
            } 

            /**
             * <p>The backup storage size.</p>
             * 
             * <strong>example:</strong>
             * <p>86672917</p>
             */
            public Builder projectBackupSize(Long projectBackupSize) {
                this.projectBackupSize = projectBackupSize;
                return this;
            }

            /**
             * <p>The total storage usage.</p>
             * 
             * <strong>example:</strong>
             * <p>56066037</p>
             */
            public Builder projectTotalSize(Long projectTotalSize) {
                this.projectTotalSize = projectTotalSize;
                return this;
            }

            /**
             * <p>&lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/tiered-storage">Tiered storage</a>
             * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/tiered-storage">Tiered storage</a> information.</p>
             */
            public Builder storageTierSize(StorageTierSize storageTierSize) {
                this.storageTierSize = storageTierSize;
                return this;
            }

            public StorageTierInfo build() {
                return new StorageTierInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetProjectResponseBody</p>
     */
    public static class TableLifecycle extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("value")
        private String value;

        private TableLifecycle(Builder builder) {
            this.type = builder.type;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TableLifecycle create() {
            return builder().build();
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String type; 
            private String value; 

            private Builder() {
            } 

            private Builder(TableLifecycle model) {
                this.type = model.type;
                this.value = model.value;
            } 

            /**
             * <p>The lifecycle type. Valid values:</p>
             * <ul>
             * <li><strong>mandatory</strong>: The LIFECYCLE clause is required. You must specify a lifecycle for the table.</li>
             * <li><strong>optional</strong>: The LIFECYCLE clause is optional when you create a table. If you do not specify a lifecycle for the table, the table remains valid permanently.</li>
             * <li><strong>inherit</strong>: If you do not specify a lifecycle for the table when you create it, the lifecycle of the table is the value of the odps.table.lifecycle.value property.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>optional</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The lifecycle of the table in days. Valid values: 1 to 37231. Default value: 37231.</p>
             * 
             * <strong>example:</strong>
             * <p>37231</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public TableLifecycle build() {
                return new TableLifecycle(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetProjectResponseBody</p>
     */
    public static class TierToLongterm extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DaysAfterLastAccessGreaterThan")
        private Long daysAfterLastAccessGreaterThan;

        @com.aliyun.core.annotation.NameInMap("DaysAfterLastModificationGreaterThan")
        private Long daysAfterLastModificationGreaterThan;

        @com.aliyun.core.annotation.NameInMap("DaysAfterLastTierModificationGreaterThan")
        private Long daysAfterLastTierModificationGreaterThan;

        private TierToLongterm(Builder builder) {
            this.daysAfterLastAccessGreaterThan = builder.daysAfterLastAccessGreaterThan;
            this.daysAfterLastModificationGreaterThan = builder.daysAfterLastModificationGreaterThan;
            this.daysAfterLastTierModificationGreaterThan = builder.daysAfterLastTierModificationGreaterThan;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TierToLongterm create() {
            return builder().build();
        }

        /**
         * @return daysAfterLastAccessGreaterThan
         */
        public Long getDaysAfterLastAccessGreaterThan() {
            return this.daysAfterLastAccessGreaterThan;
        }

        /**
         * @return daysAfterLastModificationGreaterThan
         */
        public Long getDaysAfterLastModificationGreaterThan() {
            return this.daysAfterLastModificationGreaterThan;
        }

        /**
         * @return daysAfterLastTierModificationGreaterThan
         */
        public Long getDaysAfterLastTierModificationGreaterThan() {
            return this.daysAfterLastTierModificationGreaterThan;
        }

        public static final class Builder {
            private Long daysAfterLastAccessGreaterThan; 
            private Long daysAfterLastModificationGreaterThan; 
            private Long daysAfterLastTierModificationGreaterThan; 

            private Builder() {
            } 

            private Builder(TierToLongterm model) {
                this.daysAfterLastAccessGreaterThan = model.daysAfterLastAccessGreaterThan;
                this.daysAfterLastModificationGreaterThan = model.daysAfterLastModificationGreaterThan;
                this.daysAfterLastTierModificationGreaterThan = model.daysAfterLastTierModificationGreaterThan;
            } 

            /**
             * <p>The number of days after the last access time of the data. If the number of days exceeds this value, the system automatically sets the storage tier. This corresponds to the <code>LastAccessTime</code> of the table or partition.</p>
             * <blockquote>
             * <p>If the LastAccessTime of the table or partition is empty:</p>
             * <ul>
             * <li>For tables or partitions created before October 1, 2023, the calculation is based on 00:00:00 on October 1, 2023, in the UTC+0 time zone by default.</li>
             * <li>For tables or partitions created after October 1, 2023, if the data has never been accessed, the calculation is based on the CreateTime.</li>
             * </ul>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>180</p>
             */
            public Builder daysAfterLastAccessGreaterThan(Long daysAfterLastAccessGreaterThan) {
                this.daysAfterLastAccessGreaterThan = daysAfterLastAccessGreaterThan;
                return this;
            }

            /**
             * <p>The number of days after the last modification time of the data. If the number of days exceeds this value, the system automatically sets the storage tier. This corresponds to the <code>LastModifiedTime</code> of the table or partition.</p>
             * 
             * <strong>example:</strong>
             * <p>180</p>
             */
            public Builder daysAfterLastModificationGreaterThan(Long daysAfterLastModificationGreaterThan) {
                this.daysAfterLastModificationGreaterThan = daysAfterLastModificationGreaterThan;
                return this;
            }

            /**
             * <p>The number of days since the last storage tier conversion.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder daysAfterLastTierModificationGreaterThan(Long daysAfterLastTierModificationGreaterThan) {
                this.daysAfterLastTierModificationGreaterThan = daysAfterLastTierModificationGreaterThan;
                return this;
            }

            public TierToLongterm build() {
                return new TierToLongterm(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetProjectResponseBody</p>
     */
    public static class TierToLowFrequency extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DaysAfterLastAccessGreaterThan")
        private Long daysAfterLastAccessGreaterThan;

        @com.aliyun.core.annotation.NameInMap("DaysAfterLastModificationGreaterThan")
        private Long daysAfterLastModificationGreaterThan;

        @com.aliyun.core.annotation.NameInMap("DaysAfterLastTierModificationGreaterThan")
        private Long daysAfterLastTierModificationGreaterThan;

        private TierToLowFrequency(Builder builder) {
            this.daysAfterLastAccessGreaterThan = builder.daysAfterLastAccessGreaterThan;
            this.daysAfterLastModificationGreaterThan = builder.daysAfterLastModificationGreaterThan;
            this.daysAfterLastTierModificationGreaterThan = builder.daysAfterLastTierModificationGreaterThan;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TierToLowFrequency create() {
            return builder().build();
        }

        /**
         * @return daysAfterLastAccessGreaterThan
         */
        public Long getDaysAfterLastAccessGreaterThan() {
            return this.daysAfterLastAccessGreaterThan;
        }

        /**
         * @return daysAfterLastModificationGreaterThan
         */
        public Long getDaysAfterLastModificationGreaterThan() {
            return this.daysAfterLastModificationGreaterThan;
        }

        /**
         * @return daysAfterLastTierModificationGreaterThan
         */
        public Long getDaysAfterLastTierModificationGreaterThan() {
            return this.daysAfterLastTierModificationGreaterThan;
        }

        public static final class Builder {
            private Long daysAfterLastAccessGreaterThan; 
            private Long daysAfterLastModificationGreaterThan; 
            private Long daysAfterLastTierModificationGreaterThan; 

            private Builder() {
            } 

            private Builder(TierToLowFrequency model) {
                this.daysAfterLastAccessGreaterThan = model.daysAfterLastAccessGreaterThan;
                this.daysAfterLastModificationGreaterThan = model.daysAfterLastModificationGreaterThan;
                this.daysAfterLastTierModificationGreaterThan = model.daysAfterLastTierModificationGreaterThan;
            } 

            /**
             * <p>The number of days after the last access time of the data. If the number of days exceeds this value, the system automatically sets the storage tier. This corresponds to the <code>LastAccessTime</code> of the table or partition.</p>
             * <blockquote>
             * <p>If the LastAccessTime of the table or partition is empty:</p>
             * <ul>
             * <li>For tables or partitions created before October 1, 2023, the calculation is based on 00:00:00 on October 1, 2023, in the UTC+0 time zone by default.</li>
             * <li>For tables or partitions created after October 1, 2023, if the data has never been accessed, the calculation is based on the CreateTime.</li>
             * </ul>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder daysAfterLastAccessGreaterThan(Long daysAfterLastAccessGreaterThan) {
                this.daysAfterLastAccessGreaterThan = daysAfterLastAccessGreaterThan;
                return this;
            }

            /**
             * <p>The number of days after the last modification time of the data. If the number of days exceeds this value, the system automatically sets the storage tier. This corresponds to the <code>LastModifiedTime</code> of the table or partition.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder daysAfterLastModificationGreaterThan(Long daysAfterLastModificationGreaterThan) {
                this.daysAfterLastModificationGreaterThan = daysAfterLastModificationGreaterThan;
                return this;
            }

            /**
             * <p>The number of days since the last storage tier conversion.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder daysAfterLastTierModificationGreaterThan(Long daysAfterLastTierModificationGreaterThan) {
                this.daysAfterLastTierModificationGreaterThan = daysAfterLastTierModificationGreaterThan;
                return this;
            }

            public TierToLowFrequency build() {
                return new TierToLowFrequency(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetProjectResponseBody</p>
     */
    public static class TableLifecycleConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TierToLongterm")
        private TierToLongterm tierToLongterm;

        @com.aliyun.core.annotation.NameInMap("TierToLowFrequency")
        private TierToLowFrequency tierToLowFrequency;

        private TableLifecycleConfig(Builder builder) {
            this.tierToLongterm = builder.tierToLongterm;
            this.tierToLowFrequency = builder.tierToLowFrequency;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TableLifecycleConfig create() {
            return builder().build();
        }

        /**
         * @return tierToLongterm
         */
        public TierToLongterm getTierToLongterm() {
            return this.tierToLongterm;
        }

        /**
         * @return tierToLowFrequency
         */
        public TierToLowFrequency getTierToLowFrequency() {
            return this.tierToLowFrequency;
        }

        public static final class Builder {
            private TierToLongterm tierToLongterm; 
            private TierToLowFrequency tierToLowFrequency; 

            private Builder() {
            } 

            private Builder(TableLifecycleConfig model) {
                this.tierToLongterm = model.tierToLongterm;
                this.tierToLowFrequency = model.tierToLowFrequency;
            } 

            /**
             * <p>The long-term storage identifier.</p>
             */
            public Builder tierToLongterm(TierToLongterm tierToLongterm) {
                this.tierToLongterm = tierToLongterm;
                return this;
            }

            /**
             * <p>The low-frequency storage identifier.</p>
             */
            public Builder tierToLowFrequency(TierToLowFrequency tierToLowFrequency) {
                this.tierToLowFrequency = tierToLowFrequency;
                return this;
            }

            public TableLifecycleConfig build() {
                return new TableLifecycleConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetProjectResponseBody</p>
     */
    public static class Properties extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("allowFullScan")
        private Boolean allowFullScan;

        @com.aliyun.core.annotation.NameInMap("autoMvQuotaGb")
        private Long autoMvQuotaGb;

        @com.aliyun.core.annotation.NameInMap("elderTunnelQuota")
        private String elderTunnelQuota;

        @com.aliyun.core.annotation.NameInMap("enableAutoMv")
        private Boolean enableAutoMv;

        @com.aliyun.core.annotation.NameInMap("enableDataMasking")
        private Boolean enableDataMasking;

        @com.aliyun.core.annotation.NameInMap("enableDecimal2")
        private Boolean enableDecimal2;

        @com.aliyun.core.annotation.NameInMap("enableDr")
        private Boolean enableDr;

        @com.aliyun.core.annotation.NameInMap("enableFdcCacheForce")
        private Boolean enableFdcCacheForce;

        @com.aliyun.core.annotation.NameInMap("enableTieredStorage")
        private Boolean enableTieredStorage;

        @com.aliyun.core.annotation.NameInMap("enableTunnelQuotaRoute")
        private Boolean enableTunnelQuotaRoute;

        @com.aliyun.core.annotation.NameInMap("encryption")
        private Encryption encryption;

        @com.aliyun.core.annotation.NameInMap("externalProjectProperties")
        private ExternalProjectProperties externalProjectProperties;

        @com.aliyun.core.annotation.NameInMap("fdcQuota")
        private String fdcQuota;

        @com.aliyun.core.annotation.NameInMap("retentionDays")
        private Long retentionDays;

        @com.aliyun.core.annotation.NameInMap("sqlMeteringMax")
        private String sqlMeteringMax;

        @com.aliyun.core.annotation.NameInMap("storageTierInfo")
        private StorageTierInfo storageTierInfo;

        @com.aliyun.core.annotation.NameInMap("tableLifecycle")
        private TableLifecycle tableLifecycle;

        @com.aliyun.core.annotation.NameInMap("tableLifecycleConfig")
        private TableLifecycleConfig tableLifecycleConfig;

        @com.aliyun.core.annotation.NameInMap("timezone")
        private String timezone;

        @com.aliyun.core.annotation.NameInMap("tunnelQuota")
        private String tunnelQuota;

        @com.aliyun.core.annotation.NameInMap("typeSystem")
        private String typeSystem;

        private Properties(Builder builder) {
            this.allowFullScan = builder.allowFullScan;
            this.autoMvQuotaGb = builder.autoMvQuotaGb;
            this.elderTunnelQuota = builder.elderTunnelQuota;
            this.enableAutoMv = builder.enableAutoMv;
            this.enableDataMasking = builder.enableDataMasking;
            this.enableDecimal2 = builder.enableDecimal2;
            this.enableDr = builder.enableDr;
            this.enableFdcCacheForce = builder.enableFdcCacheForce;
            this.enableTieredStorage = builder.enableTieredStorage;
            this.enableTunnelQuotaRoute = builder.enableTunnelQuotaRoute;
            this.encryption = builder.encryption;
            this.externalProjectProperties = builder.externalProjectProperties;
            this.fdcQuota = builder.fdcQuota;
            this.retentionDays = builder.retentionDays;
            this.sqlMeteringMax = builder.sqlMeteringMax;
            this.storageTierInfo = builder.storageTierInfo;
            this.tableLifecycle = builder.tableLifecycle;
            this.tableLifecycleConfig = builder.tableLifecycleConfig;
            this.timezone = builder.timezone;
            this.tunnelQuota = builder.tunnelQuota;
            this.typeSystem = builder.typeSystem;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Properties create() {
            return builder().build();
        }

        /**
         * @return allowFullScan
         */
        public Boolean getAllowFullScan() {
            return this.allowFullScan;
        }

        /**
         * @return autoMvQuotaGb
         */
        public Long getAutoMvQuotaGb() {
            return this.autoMvQuotaGb;
        }

        /**
         * @return elderTunnelQuota
         */
        public String getElderTunnelQuota() {
            return this.elderTunnelQuota;
        }

        /**
         * @return enableAutoMv
         */
        public Boolean getEnableAutoMv() {
            return this.enableAutoMv;
        }

        /**
         * @return enableDataMasking
         */
        public Boolean getEnableDataMasking() {
            return this.enableDataMasking;
        }

        /**
         * @return enableDecimal2
         */
        public Boolean getEnableDecimal2() {
            return this.enableDecimal2;
        }

        /**
         * @return enableDr
         */
        public Boolean getEnableDr() {
            return this.enableDr;
        }

        /**
         * @return enableFdcCacheForce
         */
        public Boolean getEnableFdcCacheForce() {
            return this.enableFdcCacheForce;
        }

        /**
         * @return enableTieredStorage
         */
        public Boolean getEnableTieredStorage() {
            return this.enableTieredStorage;
        }

        /**
         * @return enableTunnelQuotaRoute
         */
        public Boolean getEnableTunnelQuotaRoute() {
            return this.enableTunnelQuotaRoute;
        }

        /**
         * @return encryption
         */
        public Encryption getEncryption() {
            return this.encryption;
        }

        /**
         * @return externalProjectProperties
         */
        public ExternalProjectProperties getExternalProjectProperties() {
            return this.externalProjectProperties;
        }

        /**
         * @return fdcQuota
         */
        public String getFdcQuota() {
            return this.fdcQuota;
        }

        /**
         * @return retentionDays
         */
        public Long getRetentionDays() {
            return this.retentionDays;
        }

        /**
         * @return sqlMeteringMax
         */
        public String getSqlMeteringMax() {
            return this.sqlMeteringMax;
        }

        /**
         * @return storageTierInfo
         */
        public StorageTierInfo getStorageTierInfo() {
            return this.storageTierInfo;
        }

        /**
         * @return tableLifecycle
         */
        public TableLifecycle getTableLifecycle() {
            return this.tableLifecycle;
        }

        /**
         * @return tableLifecycleConfig
         */
        public TableLifecycleConfig getTableLifecycleConfig() {
            return this.tableLifecycleConfig;
        }

        /**
         * @return timezone
         */
        public String getTimezone() {
            return this.timezone;
        }

        /**
         * @return tunnelQuota
         */
        public String getTunnelQuota() {
            return this.tunnelQuota;
        }

        /**
         * @return typeSystem
         */
        public String getTypeSystem() {
            return this.typeSystem;
        }

        public static final class Builder {
            private Boolean allowFullScan; 
            private Long autoMvQuotaGb; 
            private String elderTunnelQuota; 
            private Boolean enableAutoMv; 
            private Boolean enableDataMasking; 
            private Boolean enableDecimal2; 
            private Boolean enableDr; 
            private Boolean enableFdcCacheForce; 
            private Boolean enableTieredStorage; 
            private Boolean enableTunnelQuotaRoute; 
            private Encryption encryption; 
            private ExternalProjectProperties externalProjectProperties; 
            private String fdcQuota; 
            private Long retentionDays; 
            private String sqlMeteringMax; 
            private StorageTierInfo storageTierInfo; 
            private TableLifecycle tableLifecycle; 
            private TableLifecycleConfig tableLifecycleConfig; 
            private String timezone; 
            private String tunnelQuota; 
            private String typeSystem; 

            private Builder() {
            } 

            private Builder(Properties model) {
                this.allowFullScan = model.allowFullScan;
                this.autoMvQuotaGb = model.autoMvQuotaGb;
                this.elderTunnelQuota = model.elderTunnelQuota;
                this.enableAutoMv = model.enableAutoMv;
                this.enableDataMasking = model.enableDataMasking;
                this.enableDecimal2 = model.enableDecimal2;
                this.enableDr = model.enableDr;
                this.enableFdcCacheForce = model.enableFdcCacheForce;
                this.enableTieredStorage = model.enableTieredStorage;
                this.enableTunnelQuotaRoute = model.enableTunnelQuotaRoute;
                this.encryption = model.encryption;
                this.externalProjectProperties = model.externalProjectProperties;
                this.fdcQuota = model.fdcQuota;
                this.retentionDays = model.retentionDays;
                this.sqlMeteringMax = model.sqlMeteringMax;
                this.storageTierInfo = model.storageTierInfo;
                this.tableLifecycle = model.tableLifecycle;
                this.tableLifecycleConfig = model.tableLifecycleConfig;
                this.timezone = model.timezone;
                this.tunnelQuota = model.tunnelQuota;
                this.typeSystem = model.typeSystem;
            } 

            /**
             * <p>Specifies whether full table scans are allowed in the project. Full table scans consume a large amount of resources. To improve processing efficiency, this feature is disabled by default.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder allowFullScan(Boolean allowFullScan) {
                this.allowFullScan = allowFullScan;
                return this;
            }

            /**
             * <p>The quota for automatic materialized views, in GB.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder autoMvQuotaGb(Long autoMvQuotaGb) {
                this.autoMvQuotaGb = autoMvQuotaGb;
                return this;
            }

            /**
             * <p>The parent group of the Data Transmission EPS resource group attached to the project. You can ignore this parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>Default_p</p>
             */
            public Builder elderTunnelQuota(String elderTunnelQuota) {
                this.elderTunnelQuota = elderTunnelQuota;
                return this;
            }

            /**
             * <p>Specifies whether automatic materialized views are enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableAutoMv(Boolean enableAutoMv) {
                this.enableAutoMv = enableAutoMv;
                return this;
            }

            /**
             * <p>Specifies whether data masking is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableDataMasking(Boolean enableDataMasking) {
                this.enableDataMasking = enableDataMasking;
                return this;
            }

            /**
             * <p>Specifies whether the DECIMAL data type of MaxCompute V2.0 is enabled for the project.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableDecimal2(Boolean enableDecimal2) {
                this.enableDecimal2 = enableDecimal2;
                return this;
            }

            /**
             * <p>Specifies whether disaster recovery is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableDr(Boolean enableDr) {
                this.enableDr = enableDr;
                return this;
            }

            /**
             * <p>Specifies whether the foreign table cache is forcibly enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableFdcCacheForce(Boolean enableFdcCacheForce) {
                this.enableFdcCacheForce = enableFdcCacheForce;
                return this;
            }

            /**
             * <p>Specifies whether &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/tiered-storage">tiered storage</a>
             * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/tiered-storage">tiered storage</a> is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableTieredStorage(Boolean enableTieredStorage) {
                this.enableTieredStorage = enableTieredStorage;
                return this;
            }

            /**
             * <p>Specifies whether routing for the Data Transmission EPS resource group is enabled.</p>
             * <ul>
             * <li>true: Data Transmission Service tasks submitted by default in this project use the bound Data Transmission EPS resource group.</li>
             * <li>false: Data Transmission Service tasks submitted by default in this project use the Data Transmission Service shared resource group.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableTunnelQuotaRoute(Boolean enableTunnelQuotaRoute) {
                this.enableTunnelQuotaRoute = enableTunnelQuotaRoute;
                return this;
            }

            /**
             * <p>The storage encryption properties.</p>
             */
            public Builder encryption(Encryption encryption) {
                this.encryption = encryption;
                return this;
            }

            /**
             * <p>The properties of the external project.</p>
             */
            public Builder externalProjectProperties(ExternalProjectProperties externalProjectProperties) {
                this.externalProjectProperties = externalProjectProperties;
                return this;
            }

            /**
             * <p>The foreign table cache quota.</p>
             * 
             * <strong>example:</strong>
             * <p>fdc_quota</p>
             */
            public Builder fdcQuota(String fdcQuota) {
                this.fdcQuota = fdcQuota;
                return this;
            }

            /**
             * <p>The retention period of backup data in days. During this period, you can restore the current version to any backed-up data version.
             * Valid values: 0 to 30. Default value: 1. A value of 0 indicates that the backup feature is disabled.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder retentionDays(Long retentionDays) {
                this.retentionDays = retentionDays;
                return this;
            }

            /**
             * <p>The maximum consumption threshold for a single SQL statement.
             * Unit: Scanned data volume (GB) × Complexity.</p>
             * 
             * <strong>example:</strong>
             * <p>1500</p>
             */
            public Builder sqlMeteringMax(String sqlMeteringMax) {
                this.sqlMeteringMax = sqlMeteringMax;
                return this;
            }

            /**
             * <p>&lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/tiered-storage">Tiered storage</a>
             * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/tiered-storage">Tiered storage</a> information.</p>
             */
            public Builder storageTierInfo(StorageTierInfo storageTierInfo) {
                this.storageTierInfo = storageTierInfo;
                return this;
            }

            /**
             * <p>The lifecycle properties of tables.</p>
             */
            public Builder tableLifecycle(TableLifecycle tableLifecycle) {
                this.tableLifecycle = tableLifecycle;
                return this;
            }

            /**
             * <p>&lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/tiered-storage#f61fc9db76nna">Tiered storage lifecycle rules</a>
             * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/tiered-storage#f61fc9db76nna">Tiered storage lifecycle rules</a> properties. After configuration, the system automatically triggers the conversion of tiered storage types based on these rules.</p>
             */
            public Builder tableLifecycleConfig(TableLifecycleConfig tableLifecycleConfig) {
                this.tableLifecycleConfig = tableLifecycleConfig;
                return this;
            }

            /**
             * <p>The time zone of the project, which corresponds to the <code>odps.sql.timezone</code> property.</p>
             * 
             * <strong>example:</strong>
             * <p>Asia/Shanghai</p>
             */
            public Builder timezone(String timezone) {
                this.timezone = timezone;
                return this;
            }

            /**
             * <p>The &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/overview-of-dts">Data Transmission Service</a>
             * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/overview-of-dts">Data Transmission Service</a> EPS resource group attached to the project.</p>
             * <ul>
             * <li><p>Default (Data Transmission Service shared EPS resource group): The project is not allowed to use Data Transmission Service (subscription) EPS resource groups. Regardless of the default Data Transmission EPS resource group setting, Data Transmission EPS resource tasks committed by default in this project automatically use the Default EPS resource group.</p>
             * </li>
             * <li><p>Data Transmission Service (subscription) EPS resource group: The project is allowed to use Data Transmission Service (subscription) EPS resource groups.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Default</p>
             */
            public Builder tunnelQuota(String tunnelQuota) {
                this.tunnelQuota = tunnelQuota;
                return this;
            }

            /**
             * <p>The data type edition. Valid values:</p>
             * <ul>
             * <li><strong>1</strong>: Edition 1.0.</li>
             * <li><strong>2</strong>: Edition 2.0.</li>
             * <li><strong>hive</strong>: Hive-compatible edition.</li>
             * </ul>
             * <p>For more information about the differences among the three data type editions, see &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/data-type-editions">Data type editions</a>
             * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/data-type-editions">Data type editions</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>2.0</p>
             */
            public Builder typeSystem(String typeSystem) {
                this.typeSystem = typeSystem;
                return this;
            }

            public Properties build() {
                return new Properties(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetProjectResponseBody</p>
     */
    public static class SaleTag extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("resourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("resourceType")
        private String resourceType;

        private SaleTag(Builder builder) {
            this.resourceId = builder.resourceId;
            this.resourceType = builder.resourceType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SaleTag create() {
            return builder().build();
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        public static final class Builder {
            private String resourceId; 
            private String resourceType; 

            private Builder() {
            } 

            private Builder(SaleTag model) {
                this.resourceId = model.resourceId;
                this.resourceType = model.resourceType;
            } 

            /**
             * <p>The instance ID of the default compute quota.</p>
             * 
             * <strong>example:</strong>
             * <p>b7afb7d1-<strong><strong>-</strong></strong>-****-c393669c307b</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The billing method of the default compute quota.</p>
             * 
             * <strong>example:</strong>
             * <p>PayAsYouGo</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            public SaleTag build() {
                return new SaleTag(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetProjectResponseBody</p>
     */
    public static class ProjectProtection extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("exceptionPolicy")
        private String exceptionPolicy;

        @com.aliyun.core.annotation.NameInMap("protected")
        private Boolean _protected;

        private ProjectProtection(Builder builder) {
            this.exceptionPolicy = builder.exceptionPolicy;
            this._protected = builder._protected;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProjectProtection create() {
            return builder().build();
        }

        /**
         * @return exceptionPolicy
         */
        public String getExceptionPolicy() {
            return this.exceptionPolicy;
        }

        /**
         * @return _protected
         */
        public Boolean get_protected() {
            return this._protected;
        }

        public static final class Builder {
            private String exceptionPolicy; 
            private Boolean _protected; 

            private Builder() {
            } 

            private Builder(ProjectProtection model) {
                this.exceptionPolicy = model.exceptionPolicy;
                this._protected = model._protected;
            } 

            /**
             * <p>If project data protection is enabled, you can configure exceptions or trusted projects to allow specified users to transfer data of specified objects to specified projects. All scenarios described in the exception policy can bypass the data protection mechanism.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *       &quot;Version&quot;: &quot;1&quot;,
             *       &quot;Statement&quot;: [
             *             {
             *                   &quot;Effect&quot;: &quot;Allow&quot;,
             *                   &quot;Principal&quot;: &quot;&quot;,
             *                   &quot;Action&quot;: [
             *                         &quot;odps:[, , ...]&quot;
             *                   ],
             *                   &quot;Resource&quot;: &quot;acs:odps:*:&quot;,
             *                   &quot;Condition&quot;: {
             *                         &quot;StringEquals&quot;: {
             *                               &quot;odps:TaskType&quot;: [
             *                                     &quot;&quot;
             *                               ]
             *                         }
             *                   }
             *             }
             *       ]
             * }</p>
             */
            public Builder exceptionPolicy(String exceptionPolicy) {
                this.exceptionPolicy = exceptionPolicy;
                return this;
            }

            /**
             * <p>Specifies whether the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/security-and-compliance/project-data-protection">data protection mechanism</a>
             * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/security-and-compliance/project-data-protection">data protection mechanism</a> is enabled for the project to prohibit or allow data streams out of the project. The default enabling status is disabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder _protected(Boolean _protected) {
                this._protected = _protected;
                return this;
            }

            public ProjectProtection build() {
                return new ProjectProtection(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetProjectResponseBody</p>
     */
    public static class SecurityProperties extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enableDownloadPrivilege")
        private Boolean enableDownloadPrivilege;

        @com.aliyun.core.annotation.NameInMap("enableNamespacePrivilege")
        private Boolean enableNamespacePrivilege;

        @com.aliyun.core.annotation.NameInMap("labelSecurity")
        private Boolean labelSecurity;

        @com.aliyun.core.annotation.NameInMap("objectCreatorHasAccessPermission")
        private Boolean objectCreatorHasAccessPermission;

        @com.aliyun.core.annotation.NameInMap("objectCreatorHasGrantPermission")
        private Boolean objectCreatorHasGrantPermission;

        @com.aliyun.core.annotation.NameInMap("projectProtection")
        private ProjectProtection projectProtection;

        @com.aliyun.core.annotation.NameInMap("usingAcl")
        private Boolean usingAcl;

        @com.aliyun.core.annotation.NameInMap("usingPolicy")
        private Boolean usingPolicy;

        private SecurityProperties(Builder builder) {
            this.enableDownloadPrivilege = builder.enableDownloadPrivilege;
            this.enableNamespacePrivilege = builder.enableNamespacePrivilege;
            this.labelSecurity = builder.labelSecurity;
            this.objectCreatorHasAccessPermission = builder.objectCreatorHasAccessPermission;
            this.objectCreatorHasGrantPermission = builder.objectCreatorHasGrantPermission;
            this.projectProtection = builder.projectProtection;
            this.usingAcl = builder.usingAcl;
            this.usingPolicy = builder.usingPolicy;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SecurityProperties create() {
            return builder().build();
        }

        /**
         * @return enableDownloadPrivilege
         */
        public Boolean getEnableDownloadPrivilege() {
            return this.enableDownloadPrivilege;
        }

        /**
         * @return enableNamespacePrivilege
         */
        public Boolean getEnableNamespacePrivilege() {
            return this.enableNamespacePrivilege;
        }

        /**
         * @return labelSecurity
         */
        public Boolean getLabelSecurity() {
            return this.labelSecurity;
        }

        /**
         * @return objectCreatorHasAccessPermission
         */
        public Boolean getObjectCreatorHasAccessPermission() {
            return this.objectCreatorHasAccessPermission;
        }

        /**
         * @return objectCreatorHasGrantPermission
         */
        public Boolean getObjectCreatorHasGrantPermission() {
            return this.objectCreatorHasGrantPermission;
        }

        /**
         * @return projectProtection
         */
        public ProjectProtection getProjectProtection() {
            return this.projectProtection;
        }

        /**
         * @return usingAcl
         */
        public Boolean getUsingAcl() {
            return this.usingAcl;
        }

        /**
         * @return usingPolicy
         */
        public Boolean getUsingPolicy() {
            return this.usingPolicy;
        }

        public static final class Builder {
            private Boolean enableDownloadPrivilege; 
            private Boolean enableNamespacePrivilege; 
            private Boolean labelSecurity; 
            private Boolean objectCreatorHasAccessPermission; 
            private Boolean objectCreatorHasGrantPermission; 
            private ProjectProtection projectProtection; 
            private Boolean usingAcl; 
            private Boolean usingPolicy; 

            private Builder() {
            } 

            private Builder(SecurityProperties model) {
                this.enableDownloadPrivilege = model.enableDownloadPrivilege;
                this.enableNamespacePrivilege = model.enableNamespacePrivilege;
                this.labelSecurity = model.labelSecurity;
                this.objectCreatorHasAccessPermission = model.objectCreatorHasAccessPermission;
                this.objectCreatorHasGrantPermission = model.objectCreatorHasGrantPermission;
                this.projectProtection = model.projectProtection;
                this.usingAcl = model.usingAcl;
                this.usingPolicy = model.usingPolicy;
            } 

            /**
             * <p>Specifies whether &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/download-control">download control</a>
             * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/label-based-access-control">download control</a> is used. By default, this feature is disabled.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enableDownloadPrivilege(Boolean enableDownloadPrivilege) {
                this.enableDownloadPrivilege = enableDownloadPrivilege;
                return this;
            }

            /**
             * <p>Specifies whether IAM permissions are enabled. Valid values:</p>
             * <ul>
             * <li>true: Enabled.</li>
             * <li>false: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enableNamespacePrivilege(Boolean enableNamespacePrivilege) {
                this.enableNamespacePrivilege = enableNamespacePrivilege;
                return this;
            }

            /**
             * <p>Specifies whether &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/label-based-access-control">label-based access control</a>
             * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/label-based-access-control">label-based access control</a> is used. By default, this feature is disabled.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder labelSecurity(Boolean labelSecurity) {
                this.labelSecurity = labelSecurity;
                return this;
            }

            /**
             * <p>Specifies whether object creators are granted access permissions on the objects they create. By default, this feature is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder objectCreatorHasAccessPermission(Boolean objectCreatorHasAccessPermission) {
                this.objectCreatorHasAccessPermission = objectCreatorHasAccessPermission;
                return this;
            }

            /**
             * <p>Specifies whether object creators are granted the permission to authorize access to the objects they create. By default, this feature is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder objectCreatorHasGrantPermission(Boolean objectCreatorHasGrantPermission) {
                this.objectCreatorHasGrantPermission = objectCreatorHasGrantPermission;
                return this;
            }

            /**
             * <p>&lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/security-and-compliance/project-data-protection">Data protection mechanism</a>
             * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/security-and-compliance/project-data-protection">Data protection mechanism</a> properties.</p>
             */
            public Builder projectProtection(ProjectProtection projectProtection) {
                this.projectProtection = projectProtection;
                return this;
            }

            /**
             * <p>Specifies whether &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/acl-based-access-control">ACL-based access control</a>
             * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/acl-based-access-control">ACL-based access control</a> is used. By default, this feature is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder usingAcl(Boolean usingAcl) {
                this.usingAcl = usingAcl;
                return this;
            }

            /**
             * <p>Specifies whether &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/policy-based-access-control-1">policy-based access control</a>
             * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/policy-based-access-control-1">policy-based access control</a> is used. By default, this feature is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder usingPolicy(Boolean usingPolicy) {
                this.usingPolicy = usingPolicy;
                return this;
            }

            public SecurityProperties build() {
                return new SecurityProperties(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetProjectResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("comment")
        private String comment;

        @com.aliyun.core.annotation.NameInMap("costStorage")
        private String costStorage;

        @com.aliyun.core.annotation.NameInMap("createdTime")
        private Long createdTime;

        @com.aliyun.core.annotation.NameInMap("defaultQuota")
        private String defaultQuota;

        @com.aliyun.core.annotation.NameInMap("ipWhiteList")
        private IpWhiteList ipWhiteList;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("productType")
        private String productType;

        @com.aliyun.core.annotation.NameInMap("properties")
        private Properties properties;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("saleTag")
        private SaleTag saleTag;

        @com.aliyun.core.annotation.NameInMap("securityProperties")
        private SecurityProperties securityProperties;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("superAdmins")
        private java.util.List<String> superAdmins;

        @com.aliyun.core.annotation.NameInMap("threeTierModel")
        private Boolean threeTierModel;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Data(Builder builder) {
            this.comment = builder.comment;
            this.costStorage = builder.costStorage;
            this.createdTime = builder.createdTime;
            this.defaultQuota = builder.defaultQuota;
            this.ipWhiteList = builder.ipWhiteList;
            this.name = builder.name;
            this.owner = builder.owner;
            this.productType = builder.productType;
            this.properties = builder.properties;
            this.regionId = builder.regionId;
            this.saleTag = builder.saleTag;
            this.securityProperties = builder.securityProperties;
            this.status = builder.status;
            this.superAdmins = builder.superAdmins;
            this.threeTierModel = builder.threeTierModel;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return costStorage
         */
        public String getCostStorage() {
            return this.costStorage;
        }

        /**
         * @return createdTime
         */
        public Long getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return defaultQuota
         */
        public String getDefaultQuota() {
            return this.defaultQuota;
        }

        /**
         * @return ipWhiteList
         */
        public IpWhiteList getIpWhiteList() {
            return this.ipWhiteList;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return productType
         */
        public String getProductType() {
            return this.productType;
        }

        /**
         * @return properties
         */
        public Properties getProperties() {
            return this.properties;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return saleTag
         */
        public SaleTag getSaleTag() {
            return this.saleTag;
        }

        /**
         * @return securityProperties
         */
        public SecurityProperties getSecurityProperties() {
            return this.securityProperties;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return superAdmins
         */
        public java.util.List<String> getSuperAdmins() {
            return this.superAdmins;
        }

        /**
         * @return threeTierModel
         */
        public Boolean getThreeTierModel() {
            return this.threeTierModel;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String comment; 
            private String costStorage; 
            private Long createdTime; 
            private String defaultQuota; 
            private IpWhiteList ipWhiteList; 
            private String name; 
            private String owner; 
            private String productType; 
            private Properties properties; 
            private String regionId; 
            private SaleTag saleTag; 
            private SecurityProperties securityProperties; 
            private String status; 
            private java.util.List<String> superAdmins; 
            private Boolean threeTierModel; 
            private String type; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.comment = model.comment;
                this.costStorage = model.costStorage;
                this.createdTime = model.createdTime;
                this.defaultQuota = model.defaultQuota;
                this.ipWhiteList = model.ipWhiteList;
                this.name = model.name;
                this.owner = model.owner;
                this.productType = model.productType;
                this.properties = model.properties;
                this.regionId = model.regionId;
                this.saleTag = model.saleTag;
                this.securityProperties = model.securityProperties;
                this.status = model.status;
                this.superAdmins = model.superAdmins;
                this.threeTierModel = model.threeTierModel;
                this.type = model.type;
            } 

            /**
             * <p>The project description.</p>
             * 
             * <strong>example:</strong>
             * <p>BI_Analysis</p>
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * <p>The total storage capacity.
             * Indicates the current storage size of the project. This storage size is consistent with the metering caliber, which is the logical storage size after compression collected at the project level.</p>
             * 
             * <strong>example:</strong>
             * <p>16489027</p>
             */
            public Builder costStorage(String costStorage) {
                this.costStorage = costStorage;
                return this;
            }

            /**
             * <p>The creation time.
             * The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1704380838000</p>
             */
            public Builder createdTime(Long createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The default compute quota.
             * Used to allocate compute resources. If no compute quota is specified, jobs initiated in this project consume resources from the default quota. For more information about compute resource usage, see &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/use-of-computing-resources">Use of computing resources</a>
             * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/use-of-computing-resources">Use of computing resources</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>os_PayAsYouGoQuota</p>
             */
            public Builder defaultQuota(String defaultQuota) {
                this.defaultQuota = defaultQuota;
                return this;
            }

            /**
             * <p>The IP address whitelist.</p>
             */
            public Builder ipWhiteList(IpWhiteList ipWhiteList) {
                this.ipWhiteList = ipWhiteList;
                return this;
            }

            /**
             * <p>The name of the project.</p>
             * 
             * <strong>example:</strong>
             * <p>odps_project</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The account information of the project owner.</p>
             * 
             * <strong>example:</strong>
             * <p>ALIYUN$odps****@aliyunid.com</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The billing method of the default compute quota.</p>
             * 
             * <strong>example:</strong>
             * <p>PayAsYouGo</p>
             */
            public Builder productType(String productType) {
                this.productType = productType;
                return this;
            }

            /**
             * <p>The basic properties of the project.</p>
             */
            public Builder properties(Properties properties) {
                this.properties = properties;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The instance ID and billing method of the default compute quota.</p>
             */
            public Builder saleTag(SaleTag saleTag) {
                this.saleTag = saleTag;
                return this;
            }

            /**
             * <p>The permission properties.</p>
             */
            public Builder securityProperties(SecurityProperties securityProperties) {
                this.securityProperties = securityProperties;
                return this;
            }

            /**
             * <p>The project status. Valid values:</p>
             * <ul>
             * <li><strong>AVAILABLE</strong>: Normal.</li>
             * <li><strong>READONLY</strong>: Read-only.</li>
             * <li><strong>FROZEN</strong>: Frozen.</li>
             * <li><strong>DELETING</strong>: Deleting.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>AVAILABLE</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The list of members who have the <code>Super_Administrator</code> role in the project.</p>
             */
            public Builder superAdmins(java.util.List<String> superAdmins) {
                this.superAdmins = superAdmins;
                return this;
            }

            /**
             * <p>Specifies whether schema-based storage is supported.
             * MaxCompute supports schemas, which are located under projects and used to categorize objects such as tables, resources, and UDFs. A project can contain multiple schemas. For more information, see &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/schema-related-operations">Schema-related operations</a>
             * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/schema-related-operations">Schema-related operations</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder threeTierModel(Boolean threeTierModel) {
                this.threeTierModel = threeTierModel;
                return this;
            }

            /**
             * <p>The project type. Valid values:</p>
             * <ul>
             * <li><strong>managed</strong>: Internal project.</li>
             * <li><strong>external</strong>: External project.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>managed</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
