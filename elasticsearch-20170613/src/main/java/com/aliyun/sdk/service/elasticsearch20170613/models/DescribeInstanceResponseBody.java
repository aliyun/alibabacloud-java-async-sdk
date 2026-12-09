// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.elasticsearch20170613.models;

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
 * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeInstanceResponseBody</p>
 */
public class DescribeInstanceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Result")
    private Result result;

    private DescribeInstanceResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.result = builder.result;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeInstanceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return result
     */
    public Result getResult() {
        return this.result;
    }

    public static final class Builder {
        private String requestId; 
        private Result result; 

        private Builder() {
        } 

        private Builder(DescribeInstanceResponseBody model) {
            this.requestId = model.requestId;
            this.result = model.result;
        } 

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>5FFD9ED4-C2EC-4E89-B22B-1ACB6FE1****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The result.</p>
         */
        public Builder result(Result result) {
            this.result = result;
            return this;
        }

        public DescribeInstanceResponseBody build() {
            return new DescribeInstanceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class AdvancedSetting extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("gcName")
        private String gcName;

        private AdvancedSetting(Builder builder) {
            this.gcName = builder.gcName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AdvancedSetting create() {
            return builder().build();
        }

        /**
         * @return gcName
         */
        public String getGcName() {
            return this.gcName;
        }

        public static final class Builder {
            private String gcName; 

            private Builder() {
            } 

            private Builder(AdvancedSetting model) {
                this.gcName = model.gcName;
            } 

            /**
             * <p>The name of the garbage collector. Valid values: CMS and G1.</p>
             * 
             * <strong>example:</strong>
             * <p>CMS</p>
             */
            public Builder gcName(String gcName) {
                this.gcName = gcName;
                return this;
            }

            public AdvancedSetting build() {
                return new AdvancedSetting(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class AliwsDicts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("fileSize")
        private Long fileSize;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("sourceType")
        private String sourceType;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private AliwsDicts(Builder builder) {
            this.fileSize = builder.fileSize;
            this.name = builder.name;
            this.sourceType = builder.sourceType;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AliwsDicts create() {
            return builder().build();
        }

        /**
         * @return fileSize
         */
        public Long getFileSize() {
            return this.fileSize;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return sourceType
         */
        public String getSourceType() {
            return this.sourceType;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Long fileSize; 
            private String name; 
            private String sourceType; 
            private String type; 

            private Builder() {
            } 

            private Builder(AliwsDicts model) {
                this.fileSize = model.fileSize;
                this.name = model.name;
                this.sourceType = model.sourceType;
                this.type = model.type;
            } 

            /**
             * <p>The size of the dictionary file. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>2782602</p>
             */
            public Builder fileSize(Long fileSize) {
                this.fileSize = fileSize;
                return this;
            }

            /**
             * <p>The name of the dictionary file.</p>
             * 
             * <strong>example:</strong>
             * <p>aliws_ext_dict.txt</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The source type of the dictionary file. Valid values:</p>
             * <ul>
             * <li>OSS: OSS. Make sure the OSS bucket is publicly readable.</li>
             * <li>ORIGIN: Open-source Elasticsearch.</li>
             * <li>UPLOAD: Uploaded file.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>OSS</p>
             */
            public Builder sourceType(String sourceType) {
                this.sourceType = sourceType;
                return this;
            }

            /**
             * <p>The type of the dictionary file. Valid values:</p>
             * <ul>
             * <li>STOP: Stopwords.</li>
             * <li>MAIN: Main dictionary.</li>
             * <li>SYNONYMS: Synonym dictionary.</li>
             * <li>ALI_WS: Alibaba Cloud dictionary.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ALI_WS</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public AliwsDicts build() {
                return new AliwsDicts(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class ClientNodeConfiguration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("amount")
        private Integer amount;

        @com.aliyun.core.annotation.NameInMap("disk")
        private Integer disk;

        @com.aliyun.core.annotation.NameInMap("diskType")
        private String diskType;

        @com.aliyun.core.annotation.NameInMap("spec")
        private String spec;

        @com.aliyun.core.annotation.NameInMap("specInfo")
        private String specInfo;

        private ClientNodeConfiguration(Builder builder) {
            this.amount = builder.amount;
            this.disk = builder.disk;
            this.diskType = builder.diskType;
            this.spec = builder.spec;
            this.specInfo = builder.specInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ClientNodeConfiguration create() {
            return builder().build();
        }

        /**
         * @return amount
         */
        public Integer getAmount() {
            return this.amount;
        }

        /**
         * @return disk
         */
        public Integer getDisk() {
            return this.disk;
        }

        /**
         * @return diskType
         */
        public String getDiskType() {
            return this.diskType;
        }

        /**
         * @return spec
         */
        public String getSpec() {
            return this.spec;
        }

        /**
         * @return specInfo
         */
        public String getSpecInfo() {
            return this.specInfo;
        }

        public static final class Builder {
            private Integer amount; 
            private Integer disk; 
            private String diskType; 
            private String spec; 
            private String specInfo; 

            private Builder() {
            } 

            private Builder(ClientNodeConfiguration model) {
                this.amount = model.amount;
                this.disk = model.disk;
                this.diskType = model.diskType;
                this.spec = model.spec;
                this.specInfo = model.specInfo;
            } 

            /**
             * <p>The number of nodes.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder amount(Integer amount) {
                this.amount = amount;
                return this;
            }

            /**
             * <p>The storage space of the node. Unit: GB.</p>
             * 
             * <strong>example:</strong>
             * <p>40</p>
             */
            public Builder disk(Integer disk) {
                this.disk = disk;
                return this;
            }

            /**
             * <p>The node storage type. Only cloud_efficiency (ultra disk) is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>cloud_efficiency</p>
             */
            public Builder diskType(String diskType) {
                this.diskType = diskType;
                return this;
            }

            /**
             * <p>The node specifications. For more information, see <a href="https://help.aliyun.com/document_detail/271718.html">Product specifications</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>elasticsearch.n4.small</p>
             */
            public Builder spec(String spec) {
                this.spec = spec;
                return this;
            }

            /**
             * <p>The description of the node specifications.</p>
             * 
             * <strong>example:</strong>
             * <p>1C 2G</p>
             */
            public Builder specInfo(String specInfo) {
                this.specInfo = specInfo;
                return this;
            }

            public ClientNodeConfiguration build() {
                return new ClientNodeConfiguration(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class DictList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("fileSize")
        private Long fileSize;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("sourceType")
        private String sourceType;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private DictList(Builder builder) {
            this.fileSize = builder.fileSize;
            this.name = builder.name;
            this.sourceType = builder.sourceType;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DictList create() {
            return builder().build();
        }

        /**
         * @return fileSize
         */
        public Long getFileSize() {
            return this.fileSize;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return sourceType
         */
        public String getSourceType() {
            return this.sourceType;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Long fileSize; 
            private String name; 
            private String sourceType; 
            private String type; 

            private Builder() {
            } 

            private Builder(DictList model) {
                this.fileSize = model.fileSize;
                this.name = model.name;
                this.sourceType = model.sourceType;
                this.type = model.type;
            } 

            /**
             * <p>The size of the dictionary file. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>2782602</p>
             */
            public Builder fileSize(Long fileSize) {
                this.fileSize = fileSize;
                return this;
            }

            /**
             * <p>The name of the dictionary file.</p>
             * 
             * <strong>example:</strong>
             * <p>SYSTEM_MAIN.dic</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The source type of the dictionary file. Valid values:</p>
             * <ul>
             * <li>OSS: OSS. Make sure the OSS bucket is publicly readable.</li>
             * <li>ORIGIN: Open-source Elasticsearch.</li>
             * <li>UPLOAD: Uploaded file.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ORIGIN</p>
             */
            public Builder sourceType(String sourceType) {
                this.sourceType = sourceType;
                return this;
            }

            /**
             * <p>The type of the dictionary file. Valid values:</p>
             * <ul>
             * <li>STOP: Stopwords.</li>
             * <li>MAIN: Main dictionary.</li>
             * <li>SYNONYMS: Synonym dictionary.</li>
             * <li>ALI_WS: Alibaba Cloud dictionary.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>MAIN</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public DictList build() {
                return new DictList(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class ElasticDataNodeConfiguration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("amount")
        private Integer amount;

        @com.aliyun.core.annotation.NameInMap("disk")
        private Integer disk;

        @com.aliyun.core.annotation.NameInMap("diskEncryption")
        private Boolean diskEncryption;

        @com.aliyun.core.annotation.NameInMap("diskType")
        private String diskType;

        @com.aliyun.core.annotation.NameInMap("spec")
        private String spec;

        @com.aliyun.core.annotation.NameInMap("specInfo")
        private String specInfo;

        private ElasticDataNodeConfiguration(Builder builder) {
            this.amount = builder.amount;
            this.disk = builder.disk;
            this.diskEncryption = builder.diskEncryption;
            this.diskType = builder.diskType;
            this.spec = builder.spec;
            this.specInfo = builder.specInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ElasticDataNodeConfiguration create() {
            return builder().build();
        }

        /**
         * @return amount
         */
        public Integer getAmount() {
            return this.amount;
        }

        /**
         * @return disk
         */
        public Integer getDisk() {
            return this.disk;
        }

        /**
         * @return diskEncryption
         */
        public Boolean getDiskEncryption() {
            return this.diskEncryption;
        }

        /**
         * @return diskType
         */
        public String getDiskType() {
            return this.diskType;
        }

        /**
         * @return spec
         */
        public String getSpec() {
            return this.spec;
        }

        /**
         * @return specInfo
         */
        public String getSpecInfo() {
            return this.specInfo;
        }

        public static final class Builder {
            private Integer amount; 
            private Integer disk; 
            private Boolean diskEncryption; 
            private String diskType; 
            private String spec; 
            private String specInfo; 

            private Builder() {
            } 

            private Builder(ElasticDataNodeConfiguration model) {
                this.amount = model.amount;
                this.disk = model.disk;
                this.diskEncryption = model.diskEncryption;
                this.diskType = model.diskType;
                this.spec = model.spec;
                this.specInfo = model.specInfo;
            } 

            /**
             * <p>The number of nodes.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder amount(Integer amount) {
                this.amount = amount;
                return this;
            }

            /**
             * <p>The storage space of the node. Unit: GB.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder disk(Integer disk) {
                this.disk = disk;
                return this;
            }

            /**
             * <p>Specifies whether to enable cloud disk encryption for the node. Valid values:</p>
             * <ul>
             * <li><p>true: Enabled.</p>
             * </li>
             * <li><p>false: Disabled.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder diskEncryption(Boolean diskEncryption) {
                this.diskEncryption = diskEncryption;
                return this;
            }

            /**
             * <p>The node storage type. Valid values:</p>
             * <ul>
             * <li>cloud_ssd: standard SSD.</li>
             * <li>cloud_essd: ESSD.</li>
             * <li>cloud_efficiency: ultra disk.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>cloud_ssd</p>
             */
            public Builder diskType(String diskType) {
                this.diskType = diskType;
                return this;
            }

            /**
             * <p>The node specifications. For more information, see <a href="https://help.aliyun.com/document_detail/271718.html">Product specifications</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>elasticsearch.sn2ne.large</p>
             */
            public Builder spec(String spec) {
                this.spec = spec;
                return this;
            }

            /**
             * <p>The description of the node specifications.</p>
             * 
             * <strong>example:</strong>
             * <p>1C 2G</p>
             */
            public Builder specInfo(String specInfo) {
                this.specInfo = specInfo;
                return this;
            }

            public ElasticDataNodeConfiguration build() {
                return new ElasticDataNodeConfiguration(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class Endpoints extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("endpoint")
        private String endpoint;

        @com.aliyun.core.annotation.NameInMap("vswitchId")
        private String vswitchId;

        @com.aliyun.core.annotation.NameInMap("zoneId")
        private String zoneId;

        private Endpoints(Builder builder) {
            this.endpoint = builder.endpoint;
            this.vswitchId = builder.vswitchId;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Endpoints create() {
            return builder().build();
        }

        /**
         * @return endpoint
         */
        public String getEndpoint() {
            return this.endpoint;
        }

        /**
         * @return vswitchId
         */
        public String getVswitchId() {
            return this.vswitchId;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String endpoint; 
            private String vswitchId; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(Endpoints model) {
                this.endpoint = model.endpoint;
                this.vswitchId = model.vswitchId;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The private endpoint of the zone.</p>
             * 
             * <strong>example:</strong>
             * <p>es-cn-xx-cn-hangzhou-h.elasticsearch.aliyuncs.com</p>
             */
            public Builder endpoint(String endpoint) {
                this.endpoint = endpoint;
                return this;
            }

            /**
             * <p>The vSwitch ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-xxx</p>
             */
            public Builder vswitchId(String vswitchId) {
                this.vswitchId = vswitchId;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-i</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public Endpoints build() {
                return new Endpoints(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class IkHotDicts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("fileSize")
        private Integer fileSize;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("sourceType")
        private String sourceType;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private IkHotDicts(Builder builder) {
            this.fileSize = builder.fileSize;
            this.name = builder.name;
            this.sourceType = builder.sourceType;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IkHotDicts create() {
            return builder().build();
        }

        /**
         * @return fileSize
         */
        public Integer getFileSize() {
            return this.fileSize;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return sourceType
         */
        public String getSourceType() {
            return this.sourceType;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Integer fileSize; 
            private String name; 
            private String sourceType; 
            private String type; 

            private Builder() {
            } 

            private Builder(IkHotDicts model) {
                this.fileSize = model.fileSize;
                this.name = model.name;
                this.sourceType = model.sourceType;
                this.type = model.type;
            } 

            /**
             * <p>The size of the dictionary file. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>6</p>
             */
            public Builder fileSize(Integer fileSize) {
                this.fileSize = fileSize;
                return this;
            }

            /**
             * <p>The dictionary file name.</p>
             * 
             * <strong>example:</strong>
             * <p>deploy_0.dic</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The source type of the dictionary file. Valid values:</p>
             * <ul>
             * <li>OSS: Object Storage Service (OSS).</li>
             * <li>ORIGIN: Previously uploaded dictionaries.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>OSS</p>
             */
            public Builder sourceType(String sourceType) {
                this.sourceType = sourceType;
                return this;
            }

            /**
             * <p>The type of the dictionary to be updated. Valid values:</p>
             * <ul>
             * <li>MAIN: IK main dictionary.</li>
             * <li>STOP: IK stop word dictionary.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>MAIN</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public IkHotDicts build() {
                return new IkHotDicts(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class KibanaConfiguration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("amount")
        private Integer amount;

        @com.aliyun.core.annotation.NameInMap("disk")
        private Integer disk;

        @com.aliyun.core.annotation.NameInMap("spec")
        private String spec;

        @com.aliyun.core.annotation.NameInMap("specInfo")
        private String specInfo;

        private KibanaConfiguration(Builder builder) {
            this.amount = builder.amount;
            this.disk = builder.disk;
            this.spec = builder.spec;
            this.specInfo = builder.specInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static KibanaConfiguration create() {
            return builder().build();
        }

        /**
         * @return amount
         */
        public Integer getAmount() {
            return this.amount;
        }

        /**
         * @return disk
         */
        public Integer getDisk() {
            return this.disk;
        }

        /**
         * @return spec
         */
        public String getSpec() {
            return this.spec;
        }

        /**
         * @return specInfo
         */
        public String getSpecInfo() {
            return this.specInfo;
        }

        public static final class Builder {
            private Integer amount; 
            private Integer disk; 
            private String spec; 
            private String specInfo; 

            private Builder() {
            } 

            private Builder(KibanaConfiguration model) {
                this.amount = model.amount;
                this.disk = model.disk;
                this.spec = model.spec;
                this.specInfo = model.specInfo;
            } 

            /**
             * <p>The number of nodes.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder amount(Integer amount) {
                this.amount = amount;
                return this;
            }

            /**
             * <p>The storage space per node. Unit: GB.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder disk(Integer disk) {
                this.disk = disk;
                return this;
            }

            /**
             * <p>The node specifications. For more information, see <a href="https://help.aliyun.com/document_detail/271718.html">Product specifications</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>elasticsearch.n4.small</p>
             */
            public Builder spec(String spec) {
                this.spec = spec;
                return this;
            }

            /**
             * <p>The description of the node specifications.</p>
             * 
             * <strong>example:</strong>
             * <p>1C 2G</p>
             */
            public Builder specInfo(String specInfo) {
                this.specInfo = specInfo;
                return this;
            }

            public KibanaConfiguration build() {
                return new KibanaConfiguration(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class MasterConfiguration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("amount")
        private Integer amount;

        @com.aliyun.core.annotation.NameInMap("disk")
        private Integer disk;

        @com.aliyun.core.annotation.NameInMap("diskType")
        private String diskType;

        @com.aliyun.core.annotation.NameInMap("spec")
        private String spec;

        @com.aliyun.core.annotation.NameInMap("specInfo")
        private String specInfo;

        private MasterConfiguration(Builder builder) {
            this.amount = builder.amount;
            this.disk = builder.disk;
            this.diskType = builder.diskType;
            this.spec = builder.spec;
            this.specInfo = builder.specInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MasterConfiguration create() {
            return builder().build();
        }

        /**
         * @return amount
         */
        public Integer getAmount() {
            return this.amount;
        }

        /**
         * @return disk
         */
        public Integer getDisk() {
            return this.disk;
        }

        /**
         * @return diskType
         */
        public String getDiskType() {
            return this.diskType;
        }

        /**
         * @return spec
         */
        public String getSpec() {
            return this.spec;
        }

        /**
         * @return specInfo
         */
        public String getSpecInfo() {
            return this.specInfo;
        }

        public static final class Builder {
            private Integer amount; 
            private Integer disk; 
            private String diskType; 
            private String spec; 
            private String specInfo; 

            private Builder() {
            } 

            private Builder(MasterConfiguration model) {
                this.amount = model.amount;
                this.disk = model.disk;
                this.diskType = model.diskType;
                this.spec = model.spec;
                this.specInfo = model.specInfo;
            } 

            /**
             * <p>The number of nodes.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder amount(Integer amount) {
                this.amount = amount;
                return this;
            }

            /**
             * <p>The storage space of the node. Unit: GB.</p>
             * 
             * <strong>example:</strong>
             * <p>40</p>
             */
            public Builder disk(Integer disk) {
                this.disk = disk;
                return this;
            }

            /**
             * <p>The node storage type. Only cloud_ssd (standard SSD) is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>cloud_ssd</p>
             */
            public Builder diskType(String diskType) {
                this.diskType = diskType;
                return this;
            }

            /**
             * <p>The node specifications. For more information, see <a href="https://help.aliyun.com/document_detail/271718.html">Product specifications</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>elasticsearch.n4.small</p>
             */
            public Builder spec(String spec) {
                this.spec = spec;
                return this;
            }

            /**
             * <p>The description of the node specifications.</p>
             * 
             * <strong>example:</strong>
             * <p>1C 2G</p>
             */
            public Builder specInfo(String specInfo) {
                this.specInfo = specInfo;
                return this;
            }

            public MasterConfiguration build() {
                return new MasterConfiguration(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class WhiteIpGroupList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("groupName")
        private String groupName;

        @com.aliyun.core.annotation.NameInMap("ips")
        private java.util.List<String> ips;

        @com.aliyun.core.annotation.NameInMap("whiteIpType")
        private String whiteIpType;

        private WhiteIpGroupList(Builder builder) {
            this.groupName = builder.groupName;
            this.ips = builder.ips;
            this.whiteIpType = builder.whiteIpType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static WhiteIpGroupList create() {
            return builder().build();
        }

        /**
         * @return groupName
         */
        public String getGroupName() {
            return this.groupName;
        }

        /**
         * @return ips
         */
        public java.util.List<String> getIps() {
            return this.ips;
        }

        /**
         * @return whiteIpType
         */
        public String getWhiteIpType() {
            return this.whiteIpType;
        }

        public static final class Builder {
            private String groupName; 
            private java.util.List<String> ips; 
            private String whiteIpType; 

            private Builder() {
            } 

            private Builder(WhiteIpGroupList model) {
                this.groupName = model.groupName;
                this.ips = model.ips;
                this.whiteIpType = model.whiteIpType;
            } 

            /**
             * <p>The name of the whitelist group. By default, the default group is included.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder groupName(String groupName) {
                this.groupName = groupName;
                return this;
            }

            /**
             * <p>The list of IP addresses in the whitelist group.</p>
             */
            public Builder ips(java.util.List<String> ips) {
                this.ips = ips;
                return this;
            }

            /**
             * <p>The whitelist type. Valid values:</p>
             * <ul>
             * <li><p>PRIVATE_ES: Elasticsearch private network.</p>
             * </li>
             * <li><p>PUBLIC_ES: Elasticsearch public network.</p>
             * </li>
             * <li><p>PRIVATE_KIBANA: Kibana private network.</p>
             * </li>
             * <li><p>PUBLIC_KIBANA: Kibana public network.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PRIVATE_ES</p>
             */
            public Builder whiteIpType(String whiteIpType) {
                this.whiteIpType = whiteIpType;
                return this;
            }

            public WhiteIpGroupList build() {
                return new WhiteIpGroupList(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class NetworkConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("vpcId")
        private String vpcId;

        @com.aliyun.core.annotation.NameInMap("vsArea")
        private String vsArea;

        @com.aliyun.core.annotation.NameInMap("vswitchId")
        private String vswitchId;

        @com.aliyun.core.annotation.NameInMap("whiteIpGroupList")
        private java.util.List<WhiteIpGroupList> whiteIpGroupList;

        private NetworkConfig(Builder builder) {
            this.type = builder.type;
            this.vpcId = builder.vpcId;
            this.vsArea = builder.vsArea;
            this.vswitchId = builder.vswitchId;
            this.whiteIpGroupList = builder.whiteIpGroupList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NetworkConfig create() {
            return builder().build();
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        /**
         * @return vsArea
         */
        public String getVsArea() {
            return this.vsArea;
        }

        /**
         * @return vswitchId
         */
        public String getVswitchId() {
            return this.vswitchId;
        }

        /**
         * @return whiteIpGroupList
         */
        public java.util.List<WhiteIpGroupList> getWhiteIpGroupList() {
            return this.whiteIpGroupList;
        }

        public static final class Builder {
            private String type; 
            private String vpcId; 
            private String vsArea; 
            private String vswitchId; 
            private java.util.List<WhiteIpGroupList> whiteIpGroupList; 

            private Builder() {
            } 

            private Builder(NetworkConfig model) {
                this.type = model.type;
                this.vpcId = model.vpcId;
                this.vsArea = model.vsArea;
                this.vswitchId = model.vswitchId;
                this.whiteIpGroupList = model.whiteIpGroupList;
            } 

            /**
             * <p>The network type. Only VPC is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The VPC ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-abc</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            /**
             * <p>The zone where the instance resides.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-b</p>
             */
            public Builder vsArea(String vsArea) {
                this.vsArea = vsArea;
                return this;
            }

            /**
             * <p>The vSwitch ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-abc</p>
             */
            public Builder vswitchId(String vswitchId) {
                this.vswitchId = vswitchId;
                return this;
            }

            /**
             * <p>The whitelist groups.</p>
             */
            public Builder whiteIpGroupList(java.util.List<WhiteIpGroupList> whiteIpGroupList) {
                this.whiteIpGroupList = whiteIpGroupList;
                return this;
            }

            public NetworkConfig build() {
                return new NetworkConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class NodeSpec extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("disk")
        private Integer disk;

        @com.aliyun.core.annotation.NameInMap("diskEncryption")
        private Boolean diskEncryption;

        @com.aliyun.core.annotation.NameInMap("diskPreference")
        private String diskPreference;

        @com.aliyun.core.annotation.NameInMap("diskType")
        private String diskType;

        @com.aliyun.core.annotation.NameInMap("performanceLevel")
        private String performanceLevel;

        @com.aliyun.core.annotation.NameInMap("spec")
        private String spec;

        @com.aliyun.core.annotation.NameInMap("specInfo")
        private String specInfo;

        private NodeSpec(Builder builder) {
            this.disk = builder.disk;
            this.diskEncryption = builder.diskEncryption;
            this.diskPreference = builder.diskPreference;
            this.diskType = builder.diskType;
            this.performanceLevel = builder.performanceLevel;
            this.spec = builder.spec;
            this.specInfo = builder.specInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NodeSpec create() {
            return builder().build();
        }

        /**
         * @return disk
         */
        public Integer getDisk() {
            return this.disk;
        }

        /**
         * @return diskEncryption
         */
        public Boolean getDiskEncryption() {
            return this.diskEncryption;
        }

        /**
         * @return diskPreference
         */
        public String getDiskPreference() {
            return this.diskPreference;
        }

        /**
         * @return diskType
         */
        public String getDiskType() {
            return this.diskType;
        }

        /**
         * @return performanceLevel
         */
        public String getPerformanceLevel() {
            return this.performanceLevel;
        }

        /**
         * @return spec
         */
        public String getSpec() {
            return this.spec;
        }

        /**
         * @return specInfo
         */
        public String getSpecInfo() {
            return this.specInfo;
        }

        public static final class Builder {
            private Integer disk; 
            private Boolean diskEncryption; 
            private String diskPreference; 
            private String diskType; 
            private String performanceLevel; 
            private String spec; 
            private String specInfo; 

            private Builder() {
            } 

            private Builder(NodeSpec model) {
                this.disk = model.disk;
                this.diskEncryption = model.diskEncryption;
                this.diskPreference = model.diskPreference;
                this.diskType = model.diskType;
                this.performanceLevel = model.performanceLevel;
                this.spec = model.spec;
                this.specInfo = model.specInfo;
            } 

            /**
             * <p>The storage space of the node. Unit: GB.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder disk(Integer disk) {
                this.disk = disk;
                return this;
            }

            /**
             * <p>Indicates whether cloud disk encryption is enabled. Valid values:</p>
             * <ul>
             * <li>true: Enabled.</li>
             * <li>false: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder diskEncryption(Boolean diskEncryption) {
                this.diskEncryption = diskEncryption;
                return this;
            }

            /**
             * <p>The storage preference. Default value: high_availability
             * high_availability (High availability)
             * high_cost_performance (High cost-performance)</p>
             * 
             * <strong>example:</strong>
             * <p>high_availability</p>
             */
            public Builder diskPreference(String diskPreference) {
                this.diskPreference = diskPreference;
                return this;
            }

            /**
             * <p>The disk type of the node. Valid values:</p>
             * <ul>
             * <li>cloud_ssd: Standard SSD.</li>
             * <li>cloud_efficiency: Ultra disk.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>cloud_ssd</p>
             */
            public Builder diskType(String diskType) {
                this.diskType = diskType;
                return this;
            }

            /**
             * <p>The performance level (PL) of the ESSD. This parameter is required when diskType is set to cloud_essd. Valid values: PL1, PL2, and PL3.</p>
             * 
             * <strong>example:</strong>
             * <p>PL1</p>
             */
            public Builder performanceLevel(String performanceLevel) {
                this.performanceLevel = performanceLevel;
                return this;
            }

            /**
             * <p>The node specifications. For more information, see <a href="https://help.aliyun.com/document_detail/271718.html">Product specifications</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>elasticsearch.n4.small</p>
             */
            public Builder spec(String spec) {
                this.spec = spec;
                return this;
            }

            /**
             * <p>The description of the node specifications.</p>
             * 
             * <strong>example:</strong>
             * <p>1C 2G</p>
             */
            public Builder specInfo(String specInfo) {
                this.specInfo = specInfo;
                return this;
            }

            public NodeSpec build() {
                return new NodeSpec(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class NodeSpread extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("nodeCount")
        private Integer nodeCount;

        @com.aliyun.core.annotation.NameInMap("role")
        private String role;

        @com.aliyun.core.annotation.NameInMap("spreadCount")
        private Integer spreadCount;

        @com.aliyun.core.annotation.NameInMap("state")
        private String state;

        private NodeSpread(Builder builder) {
            this.nodeCount = builder.nodeCount;
            this.role = builder.role;
            this.spreadCount = builder.spreadCount;
            this.state = builder.state;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NodeSpread create() {
            return builder().build();
        }

        /**
         * @return nodeCount
         */
        public Integer getNodeCount() {
            return this.nodeCount;
        }

        /**
         * @return role
         */
        public String getRole() {
            return this.role;
        }

        /**
         * @return spreadCount
         */
        public Integer getSpreadCount() {
            return this.spreadCount;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        public static final class Builder {
            private Integer nodeCount; 
            private String role; 
            private Integer spreadCount; 
            private String state; 

            private Builder() {
            } 

            private Builder(NodeSpread model) {
                this.nodeCount = model.nodeCount;
                this.role = model.role;
                this.spreadCount = model.spreadCount;
                this.state = model.state;
            } 

            /**
             * <p>The number of nodes for the role.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder nodeCount(Integer nodeCount) {
                this.nodeCount = nodeCount;
                return this;
            }

            /**
             * <p>The node role. The value is in lowercase, such as master, worker, worker_warm, or coordinating. This is different from the uppercase nodeType values returned by ListAllNode.</p>
             * 
             * <strong>example:</strong>
             * <p>worker</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>The number of spread nodes for the role. The value can be 0.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder spreadCount(Integer spreadCount) {
                this.spreadCount = spreadCount;
                return this;
            }

            /**
             * <p>The spread status. Valid values:</p>
             * <ul>
             * <li>spread: Spread.</li>
             * <li>notSpread: Not fully spread (including not configured for spread).</li>
             * <li>notInvolved: Spread not supported.
             * This parameter is not returned when the status is unknown.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>spread</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            public NodeSpread build() {
                return new NodeSpread(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class SynonymsDicts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("fileSize")
        private Long fileSize;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("sourceType")
        private String sourceType;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private SynonymsDicts(Builder builder) {
            this.fileSize = builder.fileSize;
            this.name = builder.name;
            this.sourceType = builder.sourceType;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SynonymsDicts create() {
            return builder().build();
        }

        /**
         * @return fileSize
         */
        public Long getFileSize() {
            return this.fileSize;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return sourceType
         */
        public String getSourceType() {
            return this.sourceType;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Long fileSize; 
            private String name; 
            private String sourceType; 
            private String type; 

            private Builder() {
            } 

            private Builder(SynonymsDicts model) {
                this.fileSize = model.fileSize;
                this.name = model.name;
                this.sourceType = model.sourceType;
                this.type = model.type;
            } 

            /**
             * <p>The size of the dictionary file. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>2782602</p>
             */
            public Builder fileSize(Long fileSize) {
                this.fileSize = fileSize;
                return this;
            }

            /**
             * <p>The name of the dictionary file.</p>
             * 
             * <strong>example:</strong>
             * <p>SYSTEM_MAIN.dic</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The source type.</p>
             * 
             * <strong>example:</strong>
             * <p>ORIGIN</p>
             */
            public Builder sourceType(String sourceType) {
                this.sourceType = sourceType;
                return this;
            }

            /**
             * <p>The dictionary type. Valid values:</p>
             * <ul>
             * <li><p>STOP: Stopwords.</p>
             * </li>
             * <li><p>MAIN: Main dictionary.</p>
             * </li>
             * <li><p>SYNONYMS: Synonym dictionary.</p>
             * </li>
             * <li><p>ALI_WS: Alibaba Cloud dictionary.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>STOP</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public SynonymsDicts build() {
                return new SynonymsDicts(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("tagKey")
        private String tagKey;

        @com.aliyun.core.annotation.NameInMap("tagValue")
        private String tagValue;

        private Tags(Builder builder) {
            this.tagKey = builder.tagKey;
            this.tagValue = builder.tagValue;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return tagKey
         */
        public String getTagKey() {
            return this.tagKey;
        }

        /**
         * @return tagValue
         */
        public String getTagValue() {
            return this.tagValue;
        }

        public static final class Builder {
            private String tagKey; 
            private String tagValue; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.tagKey = model.tagKey;
                this.tagValue = model.tagValue;
            } 

            /**
             * <p>The tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>env</p>
             */
            public Builder tagKey(String tagKey) {
                this.tagKey = tagKey;
                return this;
            }

            /**
             * <p>The tag value.</p>
             * 
             * <strong>example:</strong>
             * <p>dev</p>
             */
            public Builder tagValue(String tagValue) {
                this.tagValue = tagValue;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class WarmNodeConfiguration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("amount")
        private Integer amount;

        @com.aliyun.core.annotation.NameInMap("disk")
        private Integer disk;

        @com.aliyun.core.annotation.NameInMap("diskEncryption")
        private Boolean diskEncryption;

        @com.aliyun.core.annotation.NameInMap("diskPreference")
        private String diskPreference;

        @com.aliyun.core.annotation.NameInMap("diskType")
        private String diskType;

        @com.aliyun.core.annotation.NameInMap("performanceLevel")
        private String performanceLevel;

        @com.aliyun.core.annotation.NameInMap("spec")
        private String spec;

        @com.aliyun.core.annotation.NameInMap("specInfo")
        private String specInfo;

        private WarmNodeConfiguration(Builder builder) {
            this.amount = builder.amount;
            this.disk = builder.disk;
            this.diskEncryption = builder.diskEncryption;
            this.diskPreference = builder.diskPreference;
            this.diskType = builder.diskType;
            this.performanceLevel = builder.performanceLevel;
            this.spec = builder.spec;
            this.specInfo = builder.specInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static WarmNodeConfiguration create() {
            return builder().build();
        }

        /**
         * @return amount
         */
        public Integer getAmount() {
            return this.amount;
        }

        /**
         * @return disk
         */
        public Integer getDisk() {
            return this.disk;
        }

        /**
         * @return diskEncryption
         */
        public Boolean getDiskEncryption() {
            return this.diskEncryption;
        }

        /**
         * @return diskPreference
         */
        public String getDiskPreference() {
            return this.diskPreference;
        }

        /**
         * @return diskType
         */
        public String getDiskType() {
            return this.diskType;
        }

        /**
         * @return performanceLevel
         */
        public String getPerformanceLevel() {
            return this.performanceLevel;
        }

        /**
         * @return spec
         */
        public String getSpec() {
            return this.spec;
        }

        /**
         * @return specInfo
         */
        public String getSpecInfo() {
            return this.specInfo;
        }

        public static final class Builder {
            private Integer amount; 
            private Integer disk; 
            private Boolean diskEncryption; 
            private String diskPreference; 
            private String diskType; 
            private String performanceLevel; 
            private String spec; 
            private String specInfo; 

            private Builder() {
            } 

            private Builder(WarmNodeConfiguration model) {
                this.amount = model.amount;
                this.disk = model.disk;
                this.diskEncryption = model.diskEncryption;
                this.diskPreference = model.diskPreference;
                this.diskType = model.diskType;
                this.performanceLevel = model.performanceLevel;
                this.spec = model.spec;
                this.specInfo = model.specInfo;
            } 

            /**
             * <p>The number of nodes.</p>
             * 
             * <strong>example:</strong>
             * <p>6</p>
             */
            public Builder amount(Integer amount) {
                this.amount = amount;
                return this;
            }

            /**
             * <p>The storage space of the node. Unit: GB.</p>
             * 
             * <strong>example:</strong>
             * <p>500</p>
             */
            public Builder disk(Integer disk) {
                this.disk = disk;
                return this;
            }

            /**
             * <p>Specifies whether to enable cloud disk encryption. Valid values:</p>
             * <ul>
             * <li><p>true: Enabled.</p>
             * </li>
             * <li><p>false: Disabled.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder diskEncryption(Boolean diskEncryption) {
                this.diskEncryption = diskEncryption;
                return this;
            }

            /**
             * <p>The storage preference. Default value: high_availability
             * high_availability (High availability)
             * high_cost_performance (High cost-performance)</p>
             * 
             * <strong>example:</strong>
             * <p>high_availability</p>
             */
            public Builder diskPreference(String diskPreference) {
                this.diskPreference = diskPreference;
                return this;
            }

            /**
             * <p>The node storage type. Only cloud_efficiency (ultra disk) is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>cloud_efficiency</p>
             */
            public Builder diskType(String diskType) {
                this.diskType = diskType;
                return this;
            }

            /**
             * <p>The performance level (PL) of the ESSD.</p>
             * 
             * <strong>example:</strong>
             * <p>PL0</p>
             */
            public Builder performanceLevel(String performanceLevel) {
                this.performanceLevel = performanceLevel;
                return this;
            }

            /**
             * <p>The node specifications. For more information, see <a href="https://help.aliyun.com/document_detail/271718.html">Product specifications</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>elasticsearch.n4.small</p>
             */
            public Builder spec(String spec) {
                this.spec = spec;
                return this;
            }

            /**
             * <p>The description of the node specifications.</p>
             * 
             * <strong>example:</strong>
             * <p>1C 2G</p>
             */
            public Builder specInfo(String specInfo) {
                this.specInfo = specInfo;
                return this;
            }

            public WarmNodeConfiguration build() {
                return new WarmNodeConfiguration(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class ZoneInfos extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("zoneId")
        private String zoneId;

        private ZoneInfos(Builder builder) {
            this.status = builder.status;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ZoneInfos create() {
            return builder().build();
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String status; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(ZoneInfos model) {
                this.status = model.status;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The status of the zone. Valid values:</p>
             * <ul>
             * <li>ISOLATION: Offline.</li>
             * <li>NORMAL: Normal.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>NORMAL</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-b</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public ZoneInfos build() {
                return new ZoneInfos(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceResponseBody</p>
     */
    public static class Result extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("advancedDedicateMaster")
        private Boolean advancedDedicateMaster;

        @com.aliyun.core.annotation.NameInMap("advancedSetting")
        private AdvancedSetting advancedSetting;

        @com.aliyun.core.annotation.NameInMap("aliwsDicts")
        private java.util.List<AliwsDicts> aliwsDicts;

        @com.aliyun.core.annotation.NameInMap("archType")
        private String archType;

        @com.aliyun.core.annotation.NameInMap("clientNodeConfiguration")
        private ClientNodeConfiguration clientNodeConfiguration;

        @com.aliyun.core.annotation.NameInMap("createdAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("dedicateMaster")
        private Boolean dedicateMaster;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("dictList")
        private java.util.List<DictList> dictList;

        @com.aliyun.core.annotation.NameInMap("domain")
        private String domain;

        @com.aliyun.core.annotation.NameInMap("elasticDataNodeConfiguration")
        private ElasticDataNodeConfiguration elasticDataNodeConfiguration;

        @com.aliyun.core.annotation.NameInMap("enableKibanaPrivateNetwork")
        private Boolean enableKibanaPrivateNetwork;

        @com.aliyun.core.annotation.NameInMap("enableKibanaPublicNetwork")
        private Boolean enableKibanaPublicNetwork;

        @com.aliyun.core.annotation.NameInMap("enablePublic")
        private Boolean enablePublic;

        @com.aliyun.core.annotation.NameInMap("endTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("endpoints")
        private java.util.List<Endpoints> endpoints;

        @com.aliyun.core.annotation.NameInMap("esConfig")
        private java.util.Map<String, ?> esConfig;

        @com.aliyun.core.annotation.NameInMap("esIPBlacklist")
        private java.util.List<String> esIPBlacklist;

        @com.aliyun.core.annotation.NameInMap("esIPWhitelist")
        private java.util.List<String> esIPWhitelist;

        @com.aliyun.core.annotation.NameInMap("esVersion")
        private String esVersion;

        @com.aliyun.core.annotation.NameInMap("extendConfigs")
        private java.util.List<java.util.Map<String, ?>> extendConfigs;

        @com.aliyun.core.annotation.NameInMap("haveClientNode")
        private Boolean haveClientNode;

        @com.aliyun.core.annotation.NameInMap("haveKibana")
        private Boolean haveKibana;

        @com.aliyun.core.annotation.NameInMap("ikHotDicts")
        private java.util.List<IkHotDicts> ikHotDicts;

        @com.aliyun.core.annotation.NameInMap("indexNodeConfiguration")
        private IndexNodeConfiguration indexNodeConfiguration;

        @com.aliyun.core.annotation.NameInMap("inited")
        private Boolean inited;

        @com.aliyun.core.annotation.NameInMap("instanceCategory")
        private String instanceCategory;

        @com.aliyun.core.annotation.NameInMap("instanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("isNewDeployment")
        private Boolean isNewDeployment;

        @com.aliyun.core.annotation.NameInMap("kibanaConfiguration")
        private KibanaConfiguration kibanaConfiguration;

        @com.aliyun.core.annotation.NameInMap("kibanaDomain")
        private String kibanaDomain;

        @com.aliyun.core.annotation.NameInMap("kibanaIPWhitelist")
        private java.util.List<String> kibanaIPWhitelist;

        @com.aliyun.core.annotation.NameInMap("kibanaPort")
        private Integer kibanaPort;

        @com.aliyun.core.annotation.NameInMap("kibanaPrivateDomain")
        private String kibanaPrivateDomain;

        @com.aliyun.core.annotation.NameInMap("kibanaPrivateIPWhitelist")
        private java.util.List<String> kibanaPrivateIPWhitelist;

        @com.aliyun.core.annotation.NameInMap("kibanaPrivatePort")
        private String kibanaPrivatePort;

        @com.aliyun.core.annotation.NameInMap("masterConfiguration")
        private MasterConfiguration masterConfiguration;

        @com.aliyun.core.annotation.NameInMap("networkConfig")
        private NetworkConfig networkConfig;

        @com.aliyun.core.annotation.NameInMap("nodeAmount")
        private Integer nodeAmount;

        @com.aliyun.core.annotation.NameInMap("nodeSpec")
        private NodeSpec nodeSpec;

        @com.aliyun.core.annotation.NameInMap("nodeSpread")
        private java.util.List<NodeSpread> nodeSpread;

        @com.aliyun.core.annotation.NameInMap("paymentType")
        private String paymentType;

        @com.aliyun.core.annotation.NameInMap("port")
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("postpaidServiceStatus")
        private String postpaidServiceStatus;

        @com.aliyun.core.annotation.NameInMap("privateNetworkIpWhiteList")
        private java.util.List<String> privateNetworkIpWhiteList;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        @com.aliyun.core.annotation.NameInMap("publicDomain")
        private String publicDomain;

        @com.aliyun.core.annotation.NameInMap("publicIpWhitelist")
        private java.util.List<String> publicIpWhitelist;

        @com.aliyun.core.annotation.NameInMap("publicPort")
        private Integer publicPort;

        @com.aliyun.core.annotation.NameInMap("resourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("searchNodeConfiguration")
        private SearchNodeConfiguration searchNodeConfiguration;

        @com.aliyun.core.annotation.NameInMap("serviceVpc")
        private Boolean serviceVpc;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("synonymsDicts")
        private java.util.List<SynonymsDicts> synonymsDicts;

        @com.aliyun.core.annotation.NameInMap("tags")
        private java.util.List<Tags> tags;

        @com.aliyun.core.annotation.NameInMap("updatedAt")
        private String updatedAt;

        @com.aliyun.core.annotation.NameInMap("vpcInstanceId")
        private String vpcInstanceId;

        @com.aliyun.core.annotation.NameInMap("warmNode")
        private Boolean warmNode;

        @com.aliyun.core.annotation.NameInMap("warmNodeConfiguration")
        private WarmNodeConfiguration warmNodeConfiguration;

        @com.aliyun.core.annotation.NameInMap("zoneCount")
        private Integer zoneCount;

        @com.aliyun.core.annotation.NameInMap("zoneInfos")
        private java.util.List<ZoneInfos> zoneInfos;

        private Result(Builder builder) {
            this.advancedDedicateMaster = builder.advancedDedicateMaster;
            this.advancedSetting = builder.advancedSetting;
            this.aliwsDicts = builder.aliwsDicts;
            this.archType = builder.archType;
            this.clientNodeConfiguration = builder.clientNodeConfiguration;
            this.createdAt = builder.createdAt;
            this.dedicateMaster = builder.dedicateMaster;
            this.description = builder.description;
            this.dictList = builder.dictList;
            this.domain = builder.domain;
            this.elasticDataNodeConfiguration = builder.elasticDataNodeConfiguration;
            this.enableKibanaPrivateNetwork = builder.enableKibanaPrivateNetwork;
            this.enableKibanaPublicNetwork = builder.enableKibanaPublicNetwork;
            this.enablePublic = builder.enablePublic;
            this.endTime = builder.endTime;
            this.endpoints = builder.endpoints;
            this.esConfig = builder.esConfig;
            this.esIPBlacklist = builder.esIPBlacklist;
            this.esIPWhitelist = builder.esIPWhitelist;
            this.esVersion = builder.esVersion;
            this.extendConfigs = builder.extendConfigs;
            this.haveClientNode = builder.haveClientNode;
            this.haveKibana = builder.haveKibana;
            this.ikHotDicts = builder.ikHotDicts;
            this.indexNodeConfiguration = builder.indexNodeConfiguration;
            this.inited = builder.inited;
            this.instanceCategory = builder.instanceCategory;
            this.instanceId = builder.instanceId;
            this.isNewDeployment = builder.isNewDeployment;
            this.kibanaConfiguration = builder.kibanaConfiguration;
            this.kibanaDomain = builder.kibanaDomain;
            this.kibanaIPWhitelist = builder.kibanaIPWhitelist;
            this.kibanaPort = builder.kibanaPort;
            this.kibanaPrivateDomain = builder.kibanaPrivateDomain;
            this.kibanaPrivateIPWhitelist = builder.kibanaPrivateIPWhitelist;
            this.kibanaPrivatePort = builder.kibanaPrivatePort;
            this.masterConfiguration = builder.masterConfiguration;
            this.networkConfig = builder.networkConfig;
            this.nodeAmount = builder.nodeAmount;
            this.nodeSpec = builder.nodeSpec;
            this.nodeSpread = builder.nodeSpread;
            this.paymentType = builder.paymentType;
            this.port = builder.port;
            this.postpaidServiceStatus = builder.postpaidServiceStatus;
            this.privateNetworkIpWhiteList = builder.privateNetworkIpWhiteList;
            this.protocol = builder.protocol;
            this.publicDomain = builder.publicDomain;
            this.publicIpWhitelist = builder.publicIpWhitelist;
            this.publicPort = builder.publicPort;
            this.resourceGroupId = builder.resourceGroupId;
            this.searchNodeConfiguration = builder.searchNodeConfiguration;
            this.serviceVpc = builder.serviceVpc;
            this.status = builder.status;
            this.synonymsDicts = builder.synonymsDicts;
            this.tags = builder.tags;
            this.updatedAt = builder.updatedAt;
            this.vpcInstanceId = builder.vpcInstanceId;
            this.warmNode = builder.warmNode;
            this.warmNodeConfiguration = builder.warmNodeConfiguration;
            this.zoneCount = builder.zoneCount;
            this.zoneInfos = builder.zoneInfos;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Result create() {
            return builder().build();
        }

        /**
         * @return advancedDedicateMaster
         */
        public Boolean getAdvancedDedicateMaster() {
            return this.advancedDedicateMaster;
        }

        /**
         * @return advancedSetting
         */
        public AdvancedSetting getAdvancedSetting() {
            return this.advancedSetting;
        }

        /**
         * @return aliwsDicts
         */
        public java.util.List<AliwsDicts> getAliwsDicts() {
            return this.aliwsDicts;
        }

        /**
         * @return archType
         */
        public String getArchType() {
            return this.archType;
        }

        /**
         * @return clientNodeConfiguration
         */
        public ClientNodeConfiguration getClientNodeConfiguration() {
            return this.clientNodeConfiguration;
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return dedicateMaster
         */
        public Boolean getDedicateMaster() {
            return this.dedicateMaster;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return dictList
         */
        public java.util.List<DictList> getDictList() {
            return this.dictList;
        }

        /**
         * @return domain
         */
        public String getDomain() {
            return this.domain;
        }

        /**
         * @return elasticDataNodeConfiguration
         */
        public ElasticDataNodeConfiguration getElasticDataNodeConfiguration() {
            return this.elasticDataNodeConfiguration;
        }

        /**
         * @return enableKibanaPrivateNetwork
         */
        public Boolean getEnableKibanaPrivateNetwork() {
            return this.enableKibanaPrivateNetwork;
        }

        /**
         * @return enableKibanaPublicNetwork
         */
        public Boolean getEnableKibanaPublicNetwork() {
            return this.enableKibanaPublicNetwork;
        }

        /**
         * @return enablePublic
         */
        public Boolean getEnablePublic() {
            return this.enablePublic;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return endpoints
         */
        public java.util.List<Endpoints> getEndpoints() {
            return this.endpoints;
        }

        /**
         * @return esConfig
         */
        public java.util.Map<String, ?> getEsConfig() {
            return this.esConfig;
        }

        /**
         * @return esIPBlacklist
         */
        public java.util.List<String> getEsIPBlacklist() {
            return this.esIPBlacklist;
        }

        /**
         * @return esIPWhitelist
         */
        public java.util.List<String> getEsIPWhitelist() {
            return this.esIPWhitelist;
        }

        /**
         * @return esVersion
         */
        public String getEsVersion() {
            return this.esVersion;
        }

        /**
         * @return extendConfigs
         */
        public java.util.List<java.util.Map<String, ?>> getExtendConfigs() {
            return this.extendConfigs;
        }

        /**
         * @return haveClientNode
         */
        public Boolean getHaveClientNode() {
            return this.haveClientNode;
        }

        /**
         * @return haveKibana
         */
        public Boolean getHaveKibana() {
            return this.haveKibana;
        }

        /**
         * @return ikHotDicts
         */
        public java.util.List<IkHotDicts> getIkHotDicts() {
            return this.ikHotDicts;
        }

        /**
         * @return indexNodeConfiguration
         */
        public IndexNodeConfiguration getIndexNodeConfiguration() {
            return this.indexNodeConfiguration;
        }

        /**
         * @return inited
         */
        public Boolean getInited() {
            return this.inited;
        }

        /**
         * @return instanceCategory
         */
        public String getInstanceCategory() {
            return this.instanceCategory;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return isNewDeployment
         */
        public Boolean getIsNewDeployment() {
            return this.isNewDeployment;
        }

        /**
         * @return kibanaConfiguration
         */
        public KibanaConfiguration getKibanaConfiguration() {
            return this.kibanaConfiguration;
        }

        /**
         * @return kibanaDomain
         */
        public String getKibanaDomain() {
            return this.kibanaDomain;
        }

        /**
         * @return kibanaIPWhitelist
         */
        public java.util.List<String> getKibanaIPWhitelist() {
            return this.kibanaIPWhitelist;
        }

        /**
         * @return kibanaPort
         */
        public Integer getKibanaPort() {
            return this.kibanaPort;
        }

        /**
         * @return kibanaPrivateDomain
         */
        public String getKibanaPrivateDomain() {
            return this.kibanaPrivateDomain;
        }

        /**
         * @return kibanaPrivateIPWhitelist
         */
        public java.util.List<String> getKibanaPrivateIPWhitelist() {
            return this.kibanaPrivateIPWhitelist;
        }

        /**
         * @return kibanaPrivatePort
         */
        public String getKibanaPrivatePort() {
            return this.kibanaPrivatePort;
        }

        /**
         * @return masterConfiguration
         */
        public MasterConfiguration getMasterConfiguration() {
            return this.masterConfiguration;
        }

        /**
         * @return networkConfig
         */
        public NetworkConfig getNetworkConfig() {
            return this.networkConfig;
        }

        /**
         * @return nodeAmount
         */
        public Integer getNodeAmount() {
            return this.nodeAmount;
        }

        /**
         * @return nodeSpec
         */
        public NodeSpec getNodeSpec() {
            return this.nodeSpec;
        }

        /**
         * @return nodeSpread
         */
        public java.util.List<NodeSpread> getNodeSpread() {
            return this.nodeSpread;
        }

        /**
         * @return paymentType
         */
        public String getPaymentType() {
            return this.paymentType;
        }

        /**
         * @return port
         */
        public Integer getPort() {
            return this.port;
        }

        /**
         * @return postpaidServiceStatus
         */
        public String getPostpaidServiceStatus() {
            return this.postpaidServiceStatus;
        }

        /**
         * @return privateNetworkIpWhiteList
         */
        public java.util.List<String> getPrivateNetworkIpWhiteList() {
            return this.privateNetworkIpWhiteList;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        /**
         * @return publicDomain
         */
        public String getPublicDomain() {
            return this.publicDomain;
        }

        /**
         * @return publicIpWhitelist
         */
        public java.util.List<String> getPublicIpWhitelist() {
            return this.publicIpWhitelist;
        }

        /**
         * @return publicPort
         */
        public Integer getPublicPort() {
            return this.publicPort;
        }

        /**
         * @return resourceGroupId
         */
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        /**
         * @return searchNodeConfiguration
         */
        public SearchNodeConfiguration getSearchNodeConfiguration() {
            return this.searchNodeConfiguration;
        }

        /**
         * @return serviceVpc
         */
        public Boolean getServiceVpc() {
            return this.serviceVpc;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return synonymsDicts
         */
        public java.util.List<SynonymsDicts> getSynonymsDicts() {
            return this.synonymsDicts;
        }

        /**
         * @return tags
         */
        public java.util.List<Tags> getTags() {
            return this.tags;
        }

        /**
         * @return updatedAt
         */
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        /**
         * @return vpcInstanceId
         */
        public String getVpcInstanceId() {
            return this.vpcInstanceId;
        }

        /**
         * @return warmNode
         */
        public Boolean getWarmNode() {
            return this.warmNode;
        }

        /**
         * @return warmNodeConfiguration
         */
        public WarmNodeConfiguration getWarmNodeConfiguration() {
            return this.warmNodeConfiguration;
        }

        /**
         * @return zoneCount
         */
        public Integer getZoneCount() {
            return this.zoneCount;
        }

        /**
         * @return zoneInfos
         */
        public java.util.List<ZoneInfos> getZoneInfos() {
            return this.zoneInfos;
        }

        public static final class Builder {
            private Boolean advancedDedicateMaster; 
            private AdvancedSetting advancedSetting; 
            private java.util.List<AliwsDicts> aliwsDicts; 
            private String archType; 
            private ClientNodeConfiguration clientNodeConfiguration; 
            private String createdAt; 
            private Boolean dedicateMaster; 
            private String description; 
            private java.util.List<DictList> dictList; 
            private String domain; 
            private ElasticDataNodeConfiguration elasticDataNodeConfiguration; 
            private Boolean enableKibanaPrivateNetwork; 
            private Boolean enableKibanaPublicNetwork; 
            private Boolean enablePublic; 
            private Long endTime; 
            private java.util.List<Endpoints> endpoints; 
            private java.util.Map<String, ?> esConfig; 
            private java.util.List<String> esIPBlacklist; 
            private java.util.List<String> esIPWhitelist; 
            private String esVersion; 
            private java.util.List<java.util.Map<String, ?>> extendConfigs; 
            private Boolean haveClientNode; 
            private Boolean haveKibana; 
            private java.util.List<IkHotDicts> ikHotDicts; 
            private IndexNodeConfiguration indexNodeConfiguration; 
            private Boolean inited; 
            private String instanceCategory; 
            private String instanceId; 
            private Boolean isNewDeployment; 
            private KibanaConfiguration kibanaConfiguration; 
            private String kibanaDomain; 
            private java.util.List<String> kibanaIPWhitelist; 
            private Integer kibanaPort; 
            private String kibanaPrivateDomain; 
            private java.util.List<String> kibanaPrivateIPWhitelist; 
            private String kibanaPrivatePort; 
            private MasterConfiguration masterConfiguration; 
            private NetworkConfig networkConfig; 
            private Integer nodeAmount; 
            private NodeSpec nodeSpec; 
            private java.util.List<NodeSpread> nodeSpread; 
            private String paymentType; 
            private Integer port; 
            private String postpaidServiceStatus; 
            private java.util.List<String> privateNetworkIpWhiteList; 
            private String protocol; 
            private String publicDomain; 
            private java.util.List<String> publicIpWhitelist; 
            private Integer publicPort; 
            private String resourceGroupId; 
            private SearchNodeConfiguration searchNodeConfiguration; 
            private Boolean serviceVpc; 
            private String status; 
            private java.util.List<SynonymsDicts> synonymsDicts; 
            private java.util.List<Tags> tags; 
            private String updatedAt; 
            private String vpcInstanceId; 
            private Boolean warmNode; 
            private WarmNodeConfiguration warmNodeConfiguration; 
            private Integer zoneCount; 
            private java.util.List<ZoneInfos> zoneInfos; 

            private Builder() {
            } 

            private Builder(Result model) {
                this.advancedDedicateMaster = model.advancedDedicateMaster;
                this.advancedSetting = model.advancedSetting;
                this.aliwsDicts = model.aliwsDicts;
                this.archType = model.archType;
                this.clientNodeConfiguration = model.clientNodeConfiguration;
                this.createdAt = model.createdAt;
                this.dedicateMaster = model.dedicateMaster;
                this.description = model.description;
                this.dictList = model.dictList;
                this.domain = model.domain;
                this.elasticDataNodeConfiguration = model.elasticDataNodeConfiguration;
                this.enableKibanaPrivateNetwork = model.enableKibanaPrivateNetwork;
                this.enableKibanaPublicNetwork = model.enableKibanaPublicNetwork;
                this.enablePublic = model.enablePublic;
                this.endTime = model.endTime;
                this.endpoints = model.endpoints;
                this.esConfig = model.esConfig;
                this.esIPBlacklist = model.esIPBlacklist;
                this.esIPWhitelist = model.esIPWhitelist;
                this.esVersion = model.esVersion;
                this.extendConfigs = model.extendConfigs;
                this.haveClientNode = model.haveClientNode;
                this.haveKibana = model.haveKibana;
                this.ikHotDicts = model.ikHotDicts;
                this.indexNodeConfiguration = model.indexNodeConfiguration;
                this.inited = model.inited;
                this.instanceCategory = model.instanceCategory;
                this.instanceId = model.instanceId;
                this.isNewDeployment = model.isNewDeployment;
                this.kibanaConfiguration = model.kibanaConfiguration;
                this.kibanaDomain = model.kibanaDomain;
                this.kibanaIPWhitelist = model.kibanaIPWhitelist;
                this.kibanaPort = model.kibanaPort;
                this.kibanaPrivateDomain = model.kibanaPrivateDomain;
                this.kibanaPrivateIPWhitelist = model.kibanaPrivateIPWhitelist;
                this.kibanaPrivatePort = model.kibanaPrivatePort;
                this.masterConfiguration = model.masterConfiguration;
                this.networkConfig = model.networkConfig;
                this.nodeAmount = model.nodeAmount;
                this.nodeSpec = model.nodeSpec;
                this.nodeSpread = model.nodeSpread;
                this.paymentType = model.paymentType;
                this.port = model.port;
                this.postpaidServiceStatus = model.postpaidServiceStatus;
                this.privateNetworkIpWhiteList = model.privateNetworkIpWhiteList;
                this.protocol = model.protocol;
                this.publicDomain = model.publicDomain;
                this.publicIpWhitelist = model.publicIpWhitelist;
                this.publicPort = model.publicPort;
                this.resourceGroupId = model.resourceGroupId;
                this.searchNodeConfiguration = model.searchNodeConfiguration;
                this.serviceVpc = model.serviceVpc;
                this.status = model.status;
                this.synonymsDicts = model.synonymsDicts;
                this.tags = model.tags;
                this.updatedAt = model.updatedAt;
                this.vpcInstanceId = model.vpcInstanceId;
                this.warmNode = model.warmNode;
                this.warmNodeConfiguration = model.warmNodeConfiguration;
                this.zoneCount = model.zoneCount;
                this.zoneInfos = model.zoneInfos;
            } 

            /**
             * <p>Indicates whether dedicated master nodes are included. Valid values:</p>
             * <ul>
             * <li><p>true: Included.</p>
             * </li>
             * <li><p>false: Not included.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder advancedDedicateMaster(Boolean advancedDedicateMaster) {
                this.advancedDedicateMaster = advancedDedicateMaster;
                return this;
            }

            /**
             * <p>The advanced settings.</p>
             */
            public Builder advancedSetting(AdvancedSetting advancedSetting) {
                this.advancedSetting = advancedSetting;
                return this;
            }

            /**
             * <p>The Alibaba Cloud tokenizer dictionary configurations.</p>
             */
            public Builder aliwsDicts(java.util.List<AliwsDicts> aliwsDicts) {
                this.aliwsDicts = aliwsDicts;
                return this;
            }

            /**
             * <p>The deployment mode and architecture type. Valid values:</p>
             * <ul>
             * <li>exclusive: Basic management and control.</li>
             * <li>public: Cloud-native management and control.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>public</p>
             */
            public Builder archType(String archType) {
                this.archType = archType;
                return this;
            }

            /**
             * <p>The client node configuration.</p>
             */
            public Builder clientNodeConfiguration(ClientNodeConfiguration clientNodeConfiguration) {
                this.clientNodeConfiguration = clientNodeConfiguration;
                return this;
            }

            /**
             * <p>The time when the instance was created.</p>
             * 
             * <strong>example:</strong>
             * <p>2018-07-13T03:58:07.253Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> The dedicated master node.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder dedicateMaster(Boolean dedicateMaster) {
                this.dedicateMaster = dedicateMaster;
                return this;
            }

            /**
             * <p>The name of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>es-cn-abc</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The IK dictionary configurations.</p>
             */
            public Builder dictList(java.util.List<DictList> dictList) {
                this.dictList = dictList;
                return this;
            }

            /**
             * <p>The internal endpoint of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>es-cn-3h4k3axh33th9****.elasticsearch.aliyuncs.com</p>
             */
            public Builder domain(String domain) {
                this.domain = domain;
                return this;
            }

            /**
             * <p>The elastic data node configuration.</p>
             */
            public Builder elasticDataNodeConfiguration(ElasticDataNodeConfiguration elasticDataNodeConfiguration) {
                this.elasticDataNodeConfiguration = elasticDataNodeConfiguration;
                return this;
            }

            /**
             * <p>Indicates whether private network access to Kibana is enabled. Valid values:</p>
             * <ul>
             * <li><p>true: Enabled.</p>
             * </li>
             * <li><p>false: Disabled.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enableKibanaPrivateNetwork(Boolean enableKibanaPrivateNetwork) {
                this.enableKibanaPrivateNetwork = enableKibanaPrivateNetwork;
                return this;
            }

            /**
             * <p>Indicates whether public network access to Kibana is enabled. Valid values:</p>
             * <ul>
             * <li><p>true: Enabled.</p>
             * </li>
             * <li><p>false: Disabled.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableKibanaPublicNetwork(Boolean enableKibanaPublicNetwork) {
                this.enableKibanaPublicNetwork = enableKibanaPublicNetwork;
                return this;
            }

            /**
             * <p>Indicates whether the public endpoint of the instance is enabled. Valid values:</p>
             * <ul>
             * <li><p>true: Enabled.</p>
             * </li>
             * <li><p>false: Disabled.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enablePublic(Boolean enablePublic) {
                this.enablePublic = enablePublic;
                return this;
            }

            /**
             * <p>The time when the instance expires. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1715826092044</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The private domain names for each zone in a multi-zone HP_ALILB instance.</p>
             */
            public Builder endpoints(java.util.List<Endpoints> endpoints) {
                this.endpoints = endpoints;
                return this;
            }

            /**
             * <p>The YML file configuration information of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;http.cors.allow-credentials&quot;:&quot;false&quot;}</p>
             */
            public Builder esConfig(java.util.Map<String, ?> esConfig) {
                this.esConfig = esConfig;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> The private network access blacklist.</p>
             */
            public Builder esIPBlacklist(java.util.List<String> esIPBlacklist) {
                this.esIPBlacklist = esIPBlacklist;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> The private network access whitelist.</p>
             */
            public Builder esIPWhitelist(java.util.List<String> esIPWhitelist) {
                this.esIPWhitelist = esIPWhitelist;
                return this;
            }

            /**
             * <p>The version of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>6.3.2_with_X-Pack</p>
             */
            public Builder esVersion(String esVersion) {
                this.esVersion = esVersion;
                return this;
            }

            /**
             * <p>The array of extended configurations for the instance.</p>
             */
            public Builder extendConfigs(java.util.List<java.util.Map<String, ?>> extendConfigs) {
                this.extendConfigs = extendConfigs;
                return this;
            }

            /**
             * <p>Indicates whether client nodes are included. Valid values:</p>
             * <ul>
             * <li><p>true: Included.</p>
             * </li>
             * <li><p>false: Not included.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder haveClientNode(Boolean haveClientNode) {
                this.haveClientNode = haveClientNode;
                return this;
            }

            /**
             * <p>Indicates whether Kibana nodes are included. Valid values:</p>
             * <ul>
             * <li><p>true: Included.</p>
             * </li>
             * <li><p>false: Not included.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder haveKibana(Boolean haveKibana) {
                this.haveKibana = haveKibana;
                return this;
            }

            /**
             * <p>The IK dictionary hot update configuration.</p>
             */
            public Builder ikHotDicts(java.util.List<IkHotDicts> ikHotDicts) {
                this.ikHotDicts = ikHotDicts;
                return this;
            }

            /**
             * <p>The index node information. This parameter is only supported by AI engine instances.</p>
             */
            public Builder indexNodeConfiguration(IndexNodeConfiguration indexNodeConfiguration) {
                this.indexNodeConfiguration = indexNodeConfiguration;
                return this;
            }

            /**
             * <p>Indicates whether the initialization is complete.</p>
             */
            public Builder inited(Boolean inited) {
                this.inited = inited;
                return this;
            }

            /**
             * <p>The instance edition. Valid values:</p>
             * <ul>
             * <li>x-pack: Commercial Edition.</li>
             * <li>advanced/IS: Advanced Edition.</li>
             * <li>community: Basic Edition.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>advanced</p>
             */
            public Builder instanceCategory(String instanceCategory) {
                this.instanceCategory = instanceCategory;
                return this;
            }

            /**
             * <p>The instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>es-cn-3h4k3axh33th9****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>Indicates whether the new deployment architecture is used.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isNewDeployment(Boolean isNewDeployment) {
                this.isNewDeployment = isNewDeployment;
                return this;
            }

            /**
             * <p>The Kibana node configuration.</p>
             */
            public Builder kibanaConfiguration(KibanaConfiguration kibanaConfiguration) {
                this.kibanaConfiguration = kibanaConfiguration;
                return this;
            }

            /**
             * <p>The Kibana endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>es-cn-3h4k3axh33th9****.kibana.elasticsearch.aliyuncs.com</p>
             */
            public Builder kibanaDomain(String kibanaDomain) {
                this.kibanaDomain = kibanaDomain;
                return this;
            }

            /**
             * <p>The Kibana public endpoint access whitelist.</p>
             */
            public Builder kibanaIPWhitelist(java.util.List<String> kibanaIPWhitelist) {
                this.kibanaIPWhitelist = kibanaIPWhitelist;
                return this;
            }

            /**
             * <p>The access port of Kibana.</p>
             * 
             * <strong>example:</strong>
             * <p>5601</p>
             */
            public Builder kibanaPort(Integer kibanaPort) {
                this.kibanaPort = kibanaPort;
                return this;
            }

            /**
             * <p>The private endpoint of Kibana.</p>
             * 
             * <strong>example:</strong>
             * <p>es-cn-x0r3*********.elasticsearch.aliyuncs.com</p>
             */
            public Builder kibanaPrivateDomain(String kibanaPrivateDomain) {
                this.kibanaPrivateDomain = kibanaPrivateDomain;
                return this;
            }

            /**
             * <p>The Kibana private endpoint access whitelist.</p>
             */
            public Builder kibanaPrivateIPWhitelist(java.util.List<String> kibanaPrivateIPWhitelist) {
                this.kibanaPrivateIPWhitelist = kibanaPrivateIPWhitelist;
                return this;
            }

            /**
             * <p>The private port of Kibana.</p>
             * 
             * <strong>example:</strong>
             * <p>5601</p>
             */
            public Builder kibanaPrivatePort(String kibanaPrivatePort) {
                this.kibanaPrivatePort = kibanaPrivatePort;
                return this;
            }

            /**
             * <p>The master node configuration.</p>
             */
            public Builder masterConfiguration(MasterConfiguration masterConfiguration) {
                this.masterConfiguration = masterConfiguration;
                return this;
            }

            /**
             * <p>The network configurations.</p>
             */
            public Builder networkConfig(NetworkConfig networkConfig) {
                this.networkConfig = networkConfig;
                return this;
            }

            /**
             * <p>The number of data nodes in the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder nodeAmount(Integer nodeAmount) {
                this.nodeAmount = nodeAmount;
                return this;
            }

            /**
             * <p>The data node configurations.</p>
             */
            public Builder nodeSpec(NodeSpec nodeSpec) {
                this.nodeSpec = nodeSpec;
                return this;
            }

            /**
             * <p>The node spread status information.</p>
             */
            public Builder nodeSpread(java.util.List<NodeSpread> nodeSpread) {
                this.nodeSpread = nodeSpread;
                return this;
            }

            /**
             * <p>The billing method of the instance. Valid values:</p>
             * <ul>
             * <li><p>prepaid: Subscription.</p>
             * </li>
             * <li><p>postpaid: Pay-as-you-go.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>postpaid</p>
             */
            public Builder paymentType(String paymentType) {
                this.paymentType = paymentType;
                return this;
            }

            /**
             * <p>The access port of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>9200</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The status of the pay-as-you-go service added to a subscription instance. Valid values:</p>
             * <ul>
             * <li><p>active: Normal.</p>
             * </li>
             * <li><p>closed: Disabled.</p>
             * </li>
             * <li><p>indebt: Frozen due to an overdue payment.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>active</p>
             */
            public Builder postpaidServiceStatus(String postpaidServiceStatus) {
                this.postpaidServiceStatus = postpaidServiceStatus;
                return this;
            }

            /**
             * <p>The private endpoint access whitelist of the instance.</p>
             */
            public Builder privateNetworkIpWhiteList(java.util.List<String> privateNetworkIpWhiteList) {
                this.privateNetworkIpWhiteList = privateNetworkIpWhiteList;
                return this;
            }

            /**
             * <p>The access protocol. Valid values: HTTP and HTTPS.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * <p>The public endpoint of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>es-cn-3h4k3axh33th9****.elasticsearch.aliyuncs.com</p>
             */
            public Builder publicDomain(String publicDomain) {
                this.publicDomain = publicDomain;
                return this;
            }

            /**
             * <p>The public endpoint access whitelist of the instance.</p>
             */
            public Builder publicIpWhitelist(java.util.List<String> publicIpWhitelist) {
                this.publicIpWhitelist = publicIpWhitelist;
                return this;
            }

            /**
             * <p>The public network access port of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>9200</p>
             */
            public Builder publicPort(Integer publicPort) {
                this.publicPort = publicPort;
                return this;
            }

            /**
             * <p>The ID of the resource group to which the instance belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-aekzvowej3i****</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>The search node information. This parameter is only supported by AI engine instances.</p>
             */
            public Builder searchNodeConfiguration(SearchNodeConfiguration searchNodeConfiguration) {
                this.searchNodeConfiguration = searchNodeConfiguration;
                return this;
            }

            /**
             * <p>Indicates whether the VPC is a service VPC.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder serviceVpc(Boolean serviceVpc) {
                this.serviceVpc = serviceVpc;
                return this;
            }

            /**
             * <p>The status of the instance. Valid values:</p>
             * <ul>
             * <li><p>active: Normal.</p>
             * </li>
             * <li><p>activating: Activating.</p>
             * </li>
             * <li><p>inactive: Frozen.</p>
             * </li>
             * <li><p>invalid: Invalid. The cluster does not exist or is inaccessible. In this case, some fields such as domain and kibanaDomain may be missing from the response.</p>
             * </li>
             * <li><p>unknown: Unknown. The cluster does not exist or is inaccessible. In this case, some fields such as domain and kibanaDomain may be missing from the response.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>active</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The synonym dictionary configurations.</p>
             */
            public Builder synonymsDicts(java.util.List<SynonymsDicts> synonymsDicts) {
                this.synonymsDicts = synonymsDicts;
                return this;
            }

            /**
             * <p>The instance labels.</p>
             */
            public Builder tags(java.util.List<Tags> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The time when the instance was last updated.</p>
             * 
             * <strong>example:</strong>
             * <p>2018-07-13T03:58:07.253Z</p>
             */
            public Builder updatedAt(String updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            /**
             * <p>The VPC ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-bp1uag5jj38c****</p>
             */
            public Builder vpcInstanceId(String vpcInstanceId) {
                this.vpcInstanceId = vpcInstanceId;
                return this;
            }

            /**
             * <p>Indicates whether warm data nodes are enabled. Valid values:</p>
             * <ul>
             * <li><p>true: Enabled.</p>
             * </li>
             * <li><p>false: Disabled.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder warmNode(Boolean warmNode) {
                this.warmNode = warmNode;
                return this;
            }

            /**
             * <p>The warm data node configuration.</p>
             */
            public Builder warmNodeConfiguration(WarmNodeConfiguration warmNodeConfiguration) {
                this.warmNodeConfiguration = warmNodeConfiguration;
                return this;
            }

            /**
             * <p>The number of zones for the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder zoneCount(Integer zoneCount) {
                this.zoneCount = zoneCount;
                return this;
            }

            /**
             * <p>The zone information.</p>
             */
            public Builder zoneInfos(java.util.List<ZoneInfos> zoneInfos) {
                this.zoneInfos = zoneInfos;
                return this;
            }

            public Result build() {
                return new Result(this);
            } 

        } 

    }
}
