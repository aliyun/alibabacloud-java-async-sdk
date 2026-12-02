// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.esa20240910.models;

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
 * {@link BatchCreateRecordsResponseBody} extends {@link TeaModel}
 *
 * <p>BatchCreateRecordsResponseBody</p>
 */
public class BatchCreateRecordsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RecordResultList")
    private RecordResultList recordResultList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private BatchCreateRecordsResponseBody(Builder builder) {
        this.recordResultList = builder.recordResultList;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchCreateRecordsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return recordResultList
     */
    public RecordResultList getRecordResultList() {
        return this.recordResultList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private RecordResultList recordResultList; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(BatchCreateRecordsResponseBody model) {
            this.recordResultList = model.recordResultList;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of record creation results, including the details of successful and failed records.</p>
         */
        public Builder recordResultList(RecordResultList recordResultList) {
            this.recordResultList = recordResultList;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>2430E05E-1340-5773-B5E1-B743929F46F2</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public BatchCreateRecordsResponseBody build() {
            return new BatchCreateRecordsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link BatchCreateRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>BatchCreateRecordsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Algorithm")
        private Integer algorithm;

        @com.aliyun.core.annotation.NameInMap("Certificate")
        private String certificate;

        @com.aliyun.core.annotation.NameInMap("Fingerprint")
        private String fingerprint;

        @com.aliyun.core.annotation.NameInMap("Flag")
        private Integer flag;

        @com.aliyun.core.annotation.NameInMap("KeyTag")
        private Integer keyTag;

        @com.aliyun.core.annotation.NameInMap("MatchingType")
        private Integer matchingType;

        @com.aliyun.core.annotation.NameInMap("Port")
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("Priority")
        private Integer priority;

        @com.aliyun.core.annotation.NameInMap("Selector")
        private Integer selector;

        @com.aliyun.core.annotation.NameInMap("Tag")
        private String tag;

        @com.aliyun.core.annotation.NameInMap("TunnelRouteId")
        private Long tunnelRouteId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private Integer type;

        @com.aliyun.core.annotation.NameInMap("Usage")
        private Integer usage;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        @com.aliyun.core.annotation.NameInMap("VpcTunnelId")
        private Long vpcTunnelId;

        @com.aliyun.core.annotation.NameInMap("Weight")
        private Integer weight;

        private Data(Builder builder) {
            this.algorithm = builder.algorithm;
            this.certificate = builder.certificate;
            this.fingerprint = builder.fingerprint;
            this.flag = builder.flag;
            this.keyTag = builder.keyTag;
            this.matchingType = builder.matchingType;
            this.port = builder.port;
            this.priority = builder.priority;
            this.selector = builder.selector;
            this.tag = builder.tag;
            this.tunnelRouteId = builder.tunnelRouteId;
            this.type = builder.type;
            this.usage = builder.usage;
            this.value = builder.value;
            this.vpcTunnelId = builder.vpcTunnelId;
            this.weight = builder.weight;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return algorithm
         */
        public Integer getAlgorithm() {
            return this.algorithm;
        }

        /**
         * @return certificate
         */
        public String getCertificate() {
            return this.certificate;
        }

        /**
         * @return fingerprint
         */
        public String getFingerprint() {
            return this.fingerprint;
        }

        /**
         * @return flag
         */
        public Integer getFlag() {
            return this.flag;
        }

        /**
         * @return keyTag
         */
        public Integer getKeyTag() {
            return this.keyTag;
        }

        /**
         * @return matchingType
         */
        public Integer getMatchingType() {
            return this.matchingType;
        }

        /**
         * @return port
         */
        public Integer getPort() {
            return this.port;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        /**
         * @return selector
         */
        public Integer getSelector() {
            return this.selector;
        }

        /**
         * @return tag
         */
        public String getTag() {
            return this.tag;
        }

        /**
         * @return tunnelRouteId
         */
        public Long getTunnelRouteId() {
            return this.tunnelRouteId;
        }

        /**
         * @return type
         */
        public Integer getType() {
            return this.type;
        }

        /**
         * @return usage
         */
        public Integer getUsage() {
            return this.usage;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        /**
         * @return vpcTunnelId
         */
        public Long getVpcTunnelId() {
            return this.vpcTunnelId;
        }

        /**
         * @return weight
         */
        public Integer getWeight() {
            return this.weight;
        }

        public static final class Builder {
            private Integer algorithm; 
            private String certificate; 
            private String fingerprint; 
            private Integer flag; 
            private Integer keyTag; 
            private Integer matchingType; 
            private Integer port; 
            private Integer priority; 
            private Integer selector; 
            private String tag; 
            private Long tunnelRouteId; 
            private Integer type; 
            private Integer usage; 
            private String value; 
            private Long vpcTunnelId; 
            private Integer weight; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.algorithm = model.algorithm;
                this.certificate = model.certificate;
                this.fingerprint = model.fingerprint;
                this.flag = model.flag;
                this.keyTag = model.keyTag;
                this.matchingType = model.matchingType;
                this.port = model.port;
                this.priority = model.priority;
                this.selector = model.selector;
                this.tag = model.tag;
                this.tunnelRouteId = model.tunnelRouteId;
                this.type = model.type;
                this.usage = model.usage;
                this.value = model.value;
                this.vpcTunnelId = model.vpcTunnelId;
                this.weight = model.weight;
            } 

            /**
             * <p>The encryption algorithm used by the record. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter applies to CERT and SSHFP records.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder algorithm(Integer algorithm) {
                this.algorithm = algorithm;
                return this;
            }

            /**
             * <p>The public key certificate information of the record. This parameter applies to CERT, SMIMEA, and TLSA records.</p>
             * 
             * <strong>example:</strong>
             * <p>dGVzdGFkYWxrcw==</p>
             */
            public Builder certificate(String certificate) {
                this.certificate = certificate;
                return this;
            }

            /**
             * <p>The public key fingerprint of the record. This parameter applies to SSHFP records.</p>
             * 
             * <strong>example:</strong>
             * <p>abcdef1234567890</p>
             */
            public Builder fingerprint(String fingerprint) {
                this.fingerprint = fingerprint;
                return this;
            }

            /**
             * <p>The flag of the record. It indicates the priority and processing method, and applies to CAA records.</p>
             * 
             * <strong>example:</strong>
             * <p>128</p>
             */
            public Builder flag(Integer flag) {
                this.flag = flag;
                return this;
            }

            /**
             * <p>The public key identifier of the record. Valid values: <strong>0</strong> to <strong>65535</strong>. This parameter applies to CERT records.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder keyTag(Integer keyTag) {
                this.keyTag = keyTag;
                return this;
            }

            /**
             * <p>The algorithm policy used by the record to match or verify certificates. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter applies to SMIMEA and TLSA records.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder matchingType(Integer matchingType) {
                this.matchingType = matchingType;
                return this;
            }

            /**
             * <p>The port number of the record, which is associated with SRV records. This parameter applies only to SRV records.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The priority of the record. Valid values: <strong>0 to 65535</strong>. A smaller value indicates a higher priority. This parameter applies to MX, SRV, and URI records.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>The type of the certificate or public key used by the record. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter applies to SMIMEA and TLSA records.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder selector(Integer selector) {
                this.selector = selector;
                return this;
            }

            /**
             * <p>The tag of the CAA record, which indicates its specific type and purpose, such as issue, issuewild, or iodef.</p>
             * 
             * <strong>example:</strong>
             * <p>issue</p>
             */
            public Builder tag(String tag) {
                this.tag = tag;
                return this;
            }

            /**
             * <p>The ID of the referenced tunnel route. This parameter is returned only for records whose origin server type is tunnel_route.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567891</p>
             */
            public Builder tunnelRouteId(Long tunnelRouteId) {
                this.tunnelRouteId = tunnelRouteId;
                return this;
            }

            /**
             * <p>The certificate type for a CERT record or the public key type for an SSHFP record.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder type(Integer type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The usage identifier of the record. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter applies to SMIMEA and TLSA records.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder usage(Integer usage) {
                this.usage = usage;
                return this;
            }

            /**
             * <p>The record value or partial content. This parameter is included in A/AAAA, CNAME, NS, MX, TXT, CAA, SRV, and URI records. It has different meanings in different record types:</p>
             * <ul>
             * <li><strong>A/AAAA</strong>: The target IP address. If multiple IP addresses are specified, separate them with commas (,). At least one IPv4 address is required.</li>
             * <li><strong>CNAME</strong>: The target domain name.</li>
             * <li><strong>NS</strong>: The name server of the specified domain name.</li>
             * <li><strong>MX</strong>: The domain name of the valid target mail server.</li>
             * <li><strong>TXT</strong>: The valid text character string.</li>
             * <li><strong>CAA</strong>: The domain name of the valid certificate issuing authority.</li>
             * <li><strong>SRV</strong>: The domain name of the valid target host.</li>
             * <li><strong>URI</strong>: The valid URI string.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>example.com</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            /**
             * <p>The ID of the parent VPC tunnel for the referenced tunnel route. This parameter is populated by the server and returned only for records whose origin server type is tunnel_route.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890</p>
             */
            public Builder vpcTunnelId(Long vpcTunnelId) {
                this.vpcTunnelId = vpcTunnelId;
                return this;
            }

            /**
             * <p>The weight of the record. This parameter applies to SRV and URI records.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder weight(Integer weight) {
                this.weight = weight;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
    /**
     * 
     * {@link BatchCreateRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>BatchCreateRecordsResponseBody</p>
     */
    public static class Failed extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizName")
        private String bizName;

        @com.aliyun.core.annotation.NameInMap("Data")
        private Data data;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("HttpPorts")
        private String httpPorts;

        @com.aliyun.core.annotation.NameInMap("HttpsPorts")
        private String httpsPorts;

        @com.aliyun.core.annotation.NameInMap("Proxied")
        private Boolean proxied;

        @com.aliyun.core.annotation.NameInMap("RecordId")
        private Long recordId;

        @com.aliyun.core.annotation.NameInMap("RecordName")
        private String recordName;

        @com.aliyun.core.annotation.NameInMap("RecordType")
        private String recordType;

        @com.aliyun.core.annotation.NameInMap("SourceType")
        private String sourceType;

        @com.aliyun.core.annotation.NameInMap("Ttl")
        private Integer ttl;

        private Failed(Builder builder) {
            this.bizName = builder.bizName;
            this.data = builder.data;
            this.description = builder.description;
            this.httpPorts = builder.httpPorts;
            this.httpsPorts = builder.httpsPorts;
            this.proxied = builder.proxied;
            this.recordId = builder.recordId;
            this.recordName = builder.recordName;
            this.recordType = builder.recordType;
            this.sourceType = builder.sourceType;
            this.ttl = builder.ttl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Failed create() {
            return builder().build();
        }

        /**
         * @return bizName
         */
        public String getBizName() {
            return this.bizName;
        }

        /**
         * @return data
         */
        public Data getData() {
            return this.data;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return httpPorts
         */
        public String getHttpPorts() {
            return this.httpPorts;
        }

        /**
         * @return httpsPorts
         */
        public String getHttpsPorts() {
            return this.httpsPorts;
        }

        /**
         * @return proxied
         */
        public Boolean getProxied() {
            return this.proxied;
        }

        /**
         * @return recordId
         */
        public Long getRecordId() {
            return this.recordId;
        }

        /**
         * @return recordName
         */
        public String getRecordName() {
            return this.recordName;
        }

        /**
         * @return recordType
         */
        public String getRecordType() {
            return this.recordType;
        }

        /**
         * @return sourceType
         */
        public String getSourceType() {
            return this.sourceType;
        }

        /**
         * @return ttl
         */
        public Integer getTtl() {
            return this.ttl;
        }

        public static final class Builder {
            private String bizName; 
            private Data data; 
            private String description; 
            private String httpPorts; 
            private String httpsPorts; 
            private Boolean proxied; 
            private Long recordId; 
            private String recordName; 
            private String recordType; 
            private String sourceType; 
            private Integer ttl; 

            private Builder() {
            } 

            private Builder(Failed model) {
                this.bizName = model.bizName;
                this.data = model.data;
                this.description = model.description;
                this.httpPorts = model.httpPorts;
                this.httpsPorts = model.httpsPorts;
                this.proxied = model.proxied;
                this.recordId = model.recordId;
                this.recordName = model.recordName;
                this.recordType = model.recordType;
                this.sourceType = model.sourceType;
                this.ttl = model.ttl;
            } 

            /**
             * <p>The business scenario for record acceleration. Valid values:</p>
             * <ul>
             * <li><strong>image_video</strong>: videos and images.</li>
             * <li><strong>api</strong>: API operations.</li>
             * <li><strong>web</strong>: web pages.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>web</p>
             */
            public Builder bizName(String bizName) {
                this.bizName = bizName;
                return this;
            }

            /**
             * <p>The DNS information of the record, including the values and related attributes of various record types.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;value&quot;:&quot;2.2.2.2&quot;}</p>
             */
            public Builder data(Data data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The result description.</p>
             * 
             * <strong>example:</strong>
             * <p>The record name is invalid.</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The HTTP port. By default, port 80 is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>80,8080</p>
             */
            public Builder httpPorts(String httpPorts) {
                this.httpPorts = httpPorts;
                return this;
            }

            /**
             * <p>The HTTPS port. Port 443 is supported by default.</p>
             * 
             * <strong>example:</strong>
             * <p>443,8443</p>
             */
            public Builder httpsPorts(String httpsPorts) {
                this.httpsPorts = httpsPorts;
                return this;
            }

            /**
             * <p>Specifies whether proxy acceleration is enabled for the record. Only CNAME and A/AAAA records support proxy acceleration. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: Proxy acceleration is enabled.</li>
             * <li><strong>false</strong>: Proxy acceleration is disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder proxied(Boolean proxied) {
                this.proxied = proxied;
                return this;
            }

            /**
             * <p>The ID of the created record.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123</p>
             */
            public Builder recordId(Long recordId) {
                this.recordId = recordId;
                return this;
            }

            /**
             * <p>The name of the record.</p>
             * 
             * <strong>example:</strong>
             * <p>a.example.com</p>
             */
            public Builder recordName(String recordName) {
                this.recordName = recordName;
                return this;
            }

            /**
             * <p>The DNS record type, such as <strong>A/AAAA, CNAME, or TXT</strong>.</p>
             * 
             * <strong>example:</strong>
             * <p>A/AAAA</p>
             */
            public Builder recordType(String recordType) {
                this.recordType = recordType;
                return this;
            }

            /**
             * <p>The origin server type for CNAME records. This field is empty for other record types. Valid values:</p>
             * <ul>
             * <li><strong>OSS</strong>: OSS origin server.</li>
             * <li><strong>S3</strong>: S3 origin server.</li>
             * <li><strong>LB</strong>: Load balancing origin server.</li>
             * <li><strong>OP</strong>: Source IPAM pool origin server.</li>
             * <li><strong>Domain</strong>: Common domain name origin server.</li>
             * <li><strong>tunnel_route</strong>: Tunnel routing origin server.</li>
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
             * <p>The time-to-live (TTL) of the record, in seconds. A value of 1 indicates that the TTL is automatic.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder ttl(Integer ttl) {
                this.ttl = ttl;
                return this;
            }

            public Failed build() {
                return new Failed(this);
            } 

        } 

    }
    /**
     * 
     * {@link BatchCreateRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>BatchCreateRecordsResponseBody</p>
     */
    public static class SuccessData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Algorithm")
        private Integer algorithm;

        @com.aliyun.core.annotation.NameInMap("Certificate")
        private String certificate;

        @com.aliyun.core.annotation.NameInMap("Fingerprint")
        private String fingerprint;

        @com.aliyun.core.annotation.NameInMap("Flag")
        private Integer flag;

        @com.aliyun.core.annotation.NameInMap("KeyTag")
        private Integer keyTag;

        @com.aliyun.core.annotation.NameInMap("MatchingType")
        private Integer matchingType;

        @com.aliyun.core.annotation.NameInMap("Port")
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("Priority")
        private Integer priority;

        @com.aliyun.core.annotation.NameInMap("Selector")
        private Integer selector;

        @com.aliyun.core.annotation.NameInMap("Tag")
        private String tag;

        @com.aliyun.core.annotation.NameInMap("TunnelRouteId")
        private Long tunnelRouteId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private Integer type;

        @com.aliyun.core.annotation.NameInMap("Usage")
        private Integer usage;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        @com.aliyun.core.annotation.NameInMap("VpcTunnelId")
        private Long vpcTunnelId;

        @com.aliyun.core.annotation.NameInMap("Weight")
        private Integer weight;

        private SuccessData(Builder builder) {
            this.algorithm = builder.algorithm;
            this.certificate = builder.certificate;
            this.fingerprint = builder.fingerprint;
            this.flag = builder.flag;
            this.keyTag = builder.keyTag;
            this.matchingType = builder.matchingType;
            this.port = builder.port;
            this.priority = builder.priority;
            this.selector = builder.selector;
            this.tag = builder.tag;
            this.tunnelRouteId = builder.tunnelRouteId;
            this.type = builder.type;
            this.usage = builder.usage;
            this.value = builder.value;
            this.vpcTunnelId = builder.vpcTunnelId;
            this.weight = builder.weight;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuccessData create() {
            return builder().build();
        }

        /**
         * @return algorithm
         */
        public Integer getAlgorithm() {
            return this.algorithm;
        }

        /**
         * @return certificate
         */
        public String getCertificate() {
            return this.certificate;
        }

        /**
         * @return fingerprint
         */
        public String getFingerprint() {
            return this.fingerprint;
        }

        /**
         * @return flag
         */
        public Integer getFlag() {
            return this.flag;
        }

        /**
         * @return keyTag
         */
        public Integer getKeyTag() {
            return this.keyTag;
        }

        /**
         * @return matchingType
         */
        public Integer getMatchingType() {
            return this.matchingType;
        }

        /**
         * @return port
         */
        public Integer getPort() {
            return this.port;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        /**
         * @return selector
         */
        public Integer getSelector() {
            return this.selector;
        }

        /**
         * @return tag
         */
        public String getTag() {
            return this.tag;
        }

        /**
         * @return tunnelRouteId
         */
        public Long getTunnelRouteId() {
            return this.tunnelRouteId;
        }

        /**
         * @return type
         */
        public Integer getType() {
            return this.type;
        }

        /**
         * @return usage
         */
        public Integer getUsage() {
            return this.usage;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        /**
         * @return vpcTunnelId
         */
        public Long getVpcTunnelId() {
            return this.vpcTunnelId;
        }

        /**
         * @return weight
         */
        public Integer getWeight() {
            return this.weight;
        }

        public static final class Builder {
            private Integer algorithm; 
            private String certificate; 
            private String fingerprint; 
            private Integer flag; 
            private Integer keyTag; 
            private Integer matchingType; 
            private Integer port; 
            private Integer priority; 
            private Integer selector; 
            private String tag; 
            private Long tunnelRouteId; 
            private Integer type; 
            private Integer usage; 
            private String value; 
            private Long vpcTunnelId; 
            private Integer weight; 

            private Builder() {
            } 

            private Builder(SuccessData model) {
                this.algorithm = model.algorithm;
                this.certificate = model.certificate;
                this.fingerprint = model.fingerprint;
                this.flag = model.flag;
                this.keyTag = model.keyTag;
                this.matchingType = model.matchingType;
                this.port = model.port;
                this.priority = model.priority;
                this.selector = model.selector;
                this.tag = model.tag;
                this.tunnelRouteId = model.tunnelRouteId;
                this.type = model.type;
                this.usage = model.usage;
                this.value = model.value;
                this.vpcTunnelId = model.vpcTunnelId;
                this.weight = model.weight;
            } 

            /**
             * <p>The encryption algorithm used by the record. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter applies to CERT and SSHFP records.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder algorithm(Integer algorithm) {
                this.algorithm = algorithm;
                return this;
            }

            /**
             * <p>The public key certificate information of the record. This parameter applies to CERT, SMIMEA, and TLSA records.</p>
             * 
             * <strong>example:</strong>
             * <p>dGVzdGFkYWxrcw==</p>
             */
            public Builder certificate(String certificate) {
                this.certificate = certificate;
                return this;
            }

            /**
             * <p>The public key fingerprint of the record. This parameter applies to SSHFP records.</p>
             * 
             * <strong>example:</strong>
             * <p>abcdef1234567890</p>
             */
            public Builder fingerprint(String fingerprint) {
                this.fingerprint = fingerprint;
                return this;
            }

            /**
             * <p>The flag of the record. It indicates the priority and processing method, and applies to CAA records.</p>
             * 
             * <strong>example:</strong>
             * <p>128</p>
             */
            public Builder flag(Integer flag) {
                this.flag = flag;
                return this;
            }

            /**
             * <p>The public key identifier of the record. Valid values: <strong>0</strong> to <strong>65535</strong>. This parameter applies to CERT records.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder keyTag(Integer keyTag) {
                this.keyTag = keyTag;
                return this;
            }

            /**
             * <p>The algorithm policy used by the record to match or verify certificates. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter applies to SMIMEA and TLSA records.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder matchingType(Integer matchingType) {
                this.matchingType = matchingType;
                return this;
            }

            /**
             * <p>The port of the record. Valid values: <strong>0</strong> to <strong>65535</strong>. This parameter applies only to SRV records.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The priority of the record. Valid values: <strong>0 to 65535</strong>. A smaller value indicates a higher priority. This parameter applies to MX, SRV, and URI records.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>The type of the certificate or public key used by the record. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter applies to SMIMEA and TLSA records.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder selector(Integer selector) {
                this.selector = selector;
                return this;
            }

            /**
             * <p>The tag of the CAA record, which indicates its specific type and purpose, such as issue, issuewild, or iodef.</p>
             * 
             * <strong>example:</strong>
             * <p>issue</p>
             */
            public Builder tag(String tag) {
                this.tag = tag;
                return this;
            }

            /**
             * <p>The ID of the referenced tunnel route. This parameter is returned only for records whose origin server type is tunnel_route.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567891</p>
             */
            public Builder tunnelRouteId(Long tunnelRouteId) {
                this.tunnelRouteId = tunnelRouteId;
                return this;
            }

            /**
             * <p>The certificate type for a CERT record or the public key type for an SSHFP record.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder type(Integer type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The usage identifier of the record. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter applies to SMIMEA and TLSA records.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder usage(Integer usage) {
                this.usage = usage;
                return this;
            }

            /**
             * <p>The record value or partial content. This parameter is included in A/AAAA, CNAME, NS, MX, TXT, CAA, SRV, and URI records. It has different meanings in different record types:</p>
             * <ul>
             * <li><strong>A/AAAA</strong>: The IP address. If multiple IP addresses are specified, separate them with commas (,). At least one IPv4 address is required.</li>
             * <li><strong>CNAME</strong>: The target domain name.</li>
             * <li><strong>NS</strong>: The name server of the specified domain name.</li>
             * <li><strong>MX</strong>: The domain name of the valid target mail server.</li>
             * <li><strong>TXT</strong>: The valid text character string.</li>
             * <li><strong>CAA</strong>: The domain name of the valid certificate issuing authority.</li>
             * <li><strong>SRV</strong>: The domain name of the valid target host.</li>
             * <li><strong>URI</strong>: The valid URI string.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>example.com</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            /**
             * <p>The ID of the parent VPC tunnel for the referenced tunnel route. This parameter is populated by the server and returned only for records whose origin server type is tunnel_route.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890</p>
             */
            public Builder vpcTunnelId(Long vpcTunnelId) {
                this.vpcTunnelId = vpcTunnelId;
                return this;
            }

            /**
             * <p>The weight of the record. Valid values: <strong>0</strong> to <strong>65535</strong>. This parameter applies to SRV and URI records.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder weight(Integer weight) {
                this.weight = weight;
                return this;
            }

            public SuccessData build() {
                return new SuccessData(this);
            } 

        } 

    }
    /**
     * 
     * {@link BatchCreateRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>BatchCreateRecordsResponseBody</p>
     */
    public static class Success extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizName")
        private String bizName;

        @com.aliyun.core.annotation.NameInMap("Data")
        private SuccessData data;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("HttpPorts")
        private String httpPorts;

        @com.aliyun.core.annotation.NameInMap("HttpsPorts")
        private String httpsPorts;

        @com.aliyun.core.annotation.NameInMap("Proxied")
        private Boolean proxied;

        @com.aliyun.core.annotation.NameInMap("RecordId")
        private Long recordId;

        @com.aliyun.core.annotation.NameInMap("RecordName")
        private String recordName;

        @com.aliyun.core.annotation.NameInMap("RecordType")
        private String recordType;

        @com.aliyun.core.annotation.NameInMap("SourceType")
        private String sourceType;

        @com.aliyun.core.annotation.NameInMap("Ttl")
        private Integer ttl;

        private Success(Builder builder) {
            this.bizName = builder.bizName;
            this.data = builder.data;
            this.description = builder.description;
            this.httpPorts = builder.httpPorts;
            this.httpsPorts = builder.httpsPorts;
            this.proxied = builder.proxied;
            this.recordId = builder.recordId;
            this.recordName = builder.recordName;
            this.recordType = builder.recordType;
            this.sourceType = builder.sourceType;
            this.ttl = builder.ttl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Success create() {
            return builder().build();
        }

        /**
         * @return bizName
         */
        public String getBizName() {
            return this.bizName;
        }

        /**
         * @return data
         */
        public SuccessData getData() {
            return this.data;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return httpPorts
         */
        public String getHttpPorts() {
            return this.httpPorts;
        }

        /**
         * @return httpsPorts
         */
        public String getHttpsPorts() {
            return this.httpsPorts;
        }

        /**
         * @return proxied
         */
        public Boolean getProxied() {
            return this.proxied;
        }

        /**
         * @return recordId
         */
        public Long getRecordId() {
            return this.recordId;
        }

        /**
         * @return recordName
         */
        public String getRecordName() {
            return this.recordName;
        }

        /**
         * @return recordType
         */
        public String getRecordType() {
            return this.recordType;
        }

        /**
         * @return sourceType
         */
        public String getSourceType() {
            return this.sourceType;
        }

        /**
         * @return ttl
         */
        public Integer getTtl() {
            return this.ttl;
        }

        public static final class Builder {
            private String bizName; 
            private SuccessData data; 
            private String description; 
            private String httpPorts; 
            private String httpsPorts; 
            private Boolean proxied; 
            private Long recordId; 
            private String recordName; 
            private String recordType; 
            private String sourceType; 
            private Integer ttl; 

            private Builder() {
            } 

            private Builder(Success model) {
                this.bizName = model.bizName;
                this.data = model.data;
                this.description = model.description;
                this.httpPorts = model.httpPorts;
                this.httpsPorts = model.httpsPorts;
                this.proxied = model.proxied;
                this.recordId = model.recordId;
                this.recordName = model.recordName;
                this.recordType = model.recordType;
                this.sourceType = model.sourceType;
                this.ttl = model.ttl;
            } 

            /**
             * <p>The business scenario for record acceleration. Valid values:</p>
             * <ul>
             * <li><strong>image_video</strong>: videos and images.</li>
             * <li><strong>api</strong>: API operations.</li>
             * <li><strong>web</strong>: web pages.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>web</p>
             */
            public Builder bizName(String bizName) {
                this.bizName = bizName;
                return this;
            }

            /**
             * <p>The DNS information of the record.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;value&quot;:&quot;1.1.1.1&quot;}</p>
             */
            public Builder data(SuccessData data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The description of the creation result.</p>
             * 
             * <strong>example:</strong>
             * <p>success</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The HTTP port. By default, port 80 is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>80,8080</p>
             */
            public Builder httpPorts(String httpPorts) {
                this.httpPorts = httpPorts;
                return this;
            }

            /**
             * <p>The HTTPS port. Port 443 is supported by default.</p>
             * 
             * <strong>example:</strong>
             * <p>443,8443</p>
             */
            public Builder httpsPorts(String httpsPorts) {
                this.httpsPorts = httpsPorts;
                return this;
            }

            /**
             * <p>Specifies whether to enable proxy acceleration for the record. Only CNAME and A/AAAA records support proxy acceleration. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: enables proxy acceleration.</li>
             * <li><strong>false</strong>: disables proxy acceleration.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder proxied(Boolean proxied) {
                this.proxied = proxied;
                return this;
            }

            /**
             * <p>The record ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123</p>
             */
            public Builder recordId(Long recordId) {
                this.recordId = recordId;
                return this;
            }

            /**
             * <p>The name of the record.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://www.example.com">www.example.com</a></p>
             */
            public Builder recordName(String recordName) {
                this.recordName = recordName;
                return this;
            }

            /**
             * <p>The DNS record type, such as <strong>A/AAAA, CNAME, or TXT</strong>.</p>
             * 
             * <strong>example:</strong>
             * <p>A/AAAA</p>
             */
            public Builder recordType(String recordType) {
                this.recordType = recordType;
                return this;
            }

            /**
             * <p>The origin server type for CNAME records. This field is empty for other record types. Valid values:</p>
             * <ul>
             * <li><strong>OSS</strong>: OSS origin server.</li>
             * <li><strong>S3</strong>: S3 origin server.</li>
             * <li><strong>LB</strong>: Load balancing origin server.</li>
             * <li><strong>OP</strong>: Source IPAM pool origin server.</li>
             * <li><strong>Domain</strong>: Common domain name origin server.</li>
             * <li><strong>tunnel_route</strong>: Tunnel routing origin server.</li>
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
             * <p>The time-to-live (TTL) of the record, in seconds. A value of 1 indicates that the TTL is automatic.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder ttl(Integer ttl) {
                this.ttl = ttl;
                return this;
            }

            public Success build() {
                return new Success(this);
            } 

        } 

    }
    /**
     * 
     * {@link BatchCreateRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>BatchCreateRecordsResponseBody</p>
     */
    public static class RecordResultList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Failed")
        private java.util.List<Failed> failed;

        @com.aliyun.core.annotation.NameInMap("Success")
        private java.util.List<Success> success;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private RecordResultList(Builder builder) {
            this.failed = builder.failed;
            this.success = builder.success;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RecordResultList create() {
            return builder().build();
        }

        /**
         * @return failed
         */
        public java.util.List<Failed> getFailed() {
            return this.failed;
        }

        /**
         * @return success
         */
        public java.util.List<Success> getSuccess() {
            return this.success;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<Failed> failed; 
            private java.util.List<Success> success; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(RecordResultList model) {
                this.failed = model.failed;
                this.success = model.success;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The list of records that failed to be created. If the validation of the tunnel route origin server fails, the Description element returns VpcTunnel.FeatureNotEnabled, Record.TunnelRouteNotFound, Record.TunnelRouteStatusInvalid, or Record.TunnelRouteRegionUnmapped.</p>
             */
            public Builder failed(java.util.List<Failed> failed) {
                this.failed = failed;
                return this;
            }

            /**
             * <p>The list of successful records.</p>
             */
            public Builder success(java.util.List<Success> success) {
                this.success = success;
                return this;
            }

            /**
             * <p>The total number of records in the creation operation.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public RecordResultList build() {
                return new RecordResultList(this);
            } 

        } 

    }
}
