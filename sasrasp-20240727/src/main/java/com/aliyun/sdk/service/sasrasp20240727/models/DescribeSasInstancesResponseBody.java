// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sasrasp20240727.models;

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
 * {@link DescribeSasInstancesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSasInstancesResponseBody</p>
 */
public class DescribeSasInstancesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Instances")
    private java.util.List<Instances> instances;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private DescribeSasInstancesResponseBody(Builder builder) {
        this.instances = builder.instances;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSasInstancesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return instances
     */
    public java.util.List<Instances> getInstances() {
        return this.instances;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Instances> instances; 
        private String requestId; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(DescribeSasInstancesResponseBody model) {
            this.instances = model.instances;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of application protection instances.</p>
         */
        public Builder instances(java.util.List<Instances> instances) {
            this.instances = instances;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>43E763AE-E620-50FC-9859-055886036D1A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of instances that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeSasInstancesResponseBody build() {
            return new DescribeSasInstancesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSasInstancesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSasInstancesResponseBody</p>
     */
    public static class Instances extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessMethod")
        private String accessMethod;

        @com.aliyun.core.annotation.NameInMap("AgentVersion")
        private String agentVersion;

        @com.aliyun.core.annotation.NameInMap("ApplicationId")
        private String applicationId;

        @com.aliyun.core.annotation.NameInMap("ApplicationName")
        private String applicationName;

        @com.aliyun.core.annotation.NameInMap("CircuitSwitch")
        private Boolean circuitSwitch;

        @com.aliyun.core.annotation.NameInMap("HostId")
        private String hostId;

        @com.aliyun.core.annotation.NameInMap("Hostname")
        private String hostname;

        @com.aliyun.core.annotation.NameInMap("Ip")
        private String ip;

        @com.aliyun.core.annotation.NameInMap("Language")
        private String language;

        @com.aliyun.core.annotation.NameInMap("LanguageVersion")
        private String languageVersion;

        @com.aliyun.core.annotation.NameInMap("OsName")
        private String osName;

        @com.aliyun.core.annotation.NameInMap("OsVersion")
        private String osVersion;

        @com.aliyun.core.annotation.NameInMap("Pid")
        private String pid;

        @com.aliyun.core.annotation.NameInMap("RaspType")
        private String raspType;

        @com.aliyun.core.annotation.NameInMap("SaleValidity")
        private Integer saleValidity;

        @com.aliyun.core.annotation.NameInMap("State")
        private String state;

        private Instances(Builder builder) {
            this.accessMethod = builder.accessMethod;
            this.agentVersion = builder.agentVersion;
            this.applicationId = builder.applicationId;
            this.applicationName = builder.applicationName;
            this.circuitSwitch = builder.circuitSwitch;
            this.hostId = builder.hostId;
            this.hostname = builder.hostname;
            this.ip = builder.ip;
            this.language = builder.language;
            this.languageVersion = builder.languageVersion;
            this.osName = builder.osName;
            this.osVersion = builder.osVersion;
            this.pid = builder.pid;
            this.raspType = builder.raspType;
            this.saleValidity = builder.saleValidity;
            this.state = builder.state;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Instances create() {
            return builder().build();
        }

        /**
         * @return accessMethod
         */
        public String getAccessMethod() {
            return this.accessMethod;
        }

        /**
         * @return agentVersion
         */
        public String getAgentVersion() {
            return this.agentVersion;
        }

        /**
         * @return applicationId
         */
        public String getApplicationId() {
            return this.applicationId;
        }

        /**
         * @return applicationName
         */
        public String getApplicationName() {
            return this.applicationName;
        }

        /**
         * @return circuitSwitch
         */
        public Boolean getCircuitSwitch() {
            return this.circuitSwitch;
        }

        /**
         * @return hostId
         */
        public String getHostId() {
            return this.hostId;
        }

        /**
         * @return hostname
         */
        public String getHostname() {
            return this.hostname;
        }

        /**
         * @return ip
         */
        public String getIp() {
            return this.ip;
        }

        /**
         * @return language
         */
        public String getLanguage() {
            return this.language;
        }

        /**
         * @return languageVersion
         */
        public String getLanguageVersion() {
            return this.languageVersion;
        }

        /**
         * @return osName
         */
        public String getOsName() {
            return this.osName;
        }

        /**
         * @return osVersion
         */
        public String getOsVersion() {
            return this.osVersion;
        }

        /**
         * @return pid
         */
        public String getPid() {
            return this.pid;
        }

        /**
         * @return raspType
         */
        public String getRaspType() {
            return this.raspType;
        }

        /**
         * @return saleValidity
         */
        public Integer getSaleValidity() {
            return this.saleValidity;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        public static final class Builder {
            private String accessMethod; 
            private String agentVersion; 
            private String applicationId; 
            private String applicationName; 
            private Boolean circuitSwitch; 
            private String hostId; 
            private String hostname; 
            private String ip; 
            private String language; 
            private String languageVersion; 
            private String osName; 
            private String osVersion; 
            private String pid; 
            private String raspType; 
            private Integer saleValidity; 
            private String state; 

            private Builder() {
            } 

            private Builder(Instances model) {
                this.accessMethod = model.accessMethod;
                this.agentVersion = model.agentVersion;
                this.applicationId = model.applicationId;
                this.applicationName = model.applicationName;
                this.circuitSwitch = model.circuitSwitch;
                this.hostId = model.hostId;
                this.hostname = model.hostname;
                this.ip = model.ip;
                this.language = model.language;
                this.languageVersion = model.languageVersion;
                this.osName = model.osName;
                this.osVersion = model.osVersion;
                this.pid = model.pid;
                this.raspType = model.raspType;
                this.saleValidity = model.saleValidity;
                this.state = model.state;
            } 

            /**
             * <p>The access method of the instance. Valid values:</p>
             * <ul>
             * <li>ATTACH: Automatic access.</li>
             * <li>MANUAL: Manual access.</li>
             * <li>ACK: ACK access.</li>
             * <li>SAE: SAE access.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ATTACH</p>
             */
            public Builder accessMethod(String accessMethod) {
                this.accessMethod = accessMethod;
                return this;
            }

            /**
             * <p>The version of the RASP agent.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0.1</p>
             */
            public Builder agentVersion(String agentVersion) {
                this.agentVersion = agentVersion;
                return this;
            }

            /**
             * <p>The application ID.</p>
             * 
             * <strong>example:</strong>
             * <p>67c7bf86301e0b331dda69fb</p>
             */
            public Builder applicationId(String applicationId) {
                this.applicationId = applicationId;
                return this;
            }

            /**
             * <p>The application name.</p>
             * 
             * <strong>example:</strong>
             * <p>Multi-template application verification</p>
             */
            public Builder applicationName(String applicationName) {
                this.applicationName = applicationName;
                return this;
            }

            /**
             * <p>Specifies whether protection circuit breaking is triggered. Valid values:</p>
             * <ul>
             * <li>true: Circuit breaking is triggered.</li>
             * <li>false: Circuit breaking is not triggered.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder circuitSwitch(Boolean circuitSwitch) {
                this.circuitSwitch = circuitSwitch;
                return this;
            }

            /**
             * <p>The host ID.</p>
             * 
             * <strong>example:</strong>
             * <p>100.120.160.154</p>
             */
            public Builder hostId(String hostId) {
                this.hostId = hostId;
                return this;
            }

            /**
             * <p>The hostname of the host where the instance resides.</p>
             * 
             * <strong>example:</strong>
             * <p>myhost</p>
             */
            public Builder hostname(String hostname) {
                this.hostname = hostname;
                return this;
            }

            /**
             * <p>The IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>113.77.105.73</p>
             */
            public Builder ip(String ip) {
                this.ip = ip;
                return this;
            }

            /**
             * <p>The programming language used by the application. Valid values:</p>
             * <ul>
             * <li>java: Java.</li>
             * <li>nodejs: Node.js.</li>
             * <li>php: PHP.</li>
             * <li>python: Python.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>php</p>
             */
            public Builder language(String language) {
                this.language = language;
                return this;
            }

            /**
             * <p>The version of the programming language used by the application.</p>
             * 
             * <strong>example:</strong>
             * <p>1.8</p>
             */
            public Builder languageVersion(String languageVersion) {
                this.languageVersion = languageVersion;
                return this;
            }

            /**
             * <p>The name of the operating system.</p>
             * 
             * <strong>example:</strong>
             * <p>linux</p>
             */
            public Builder osName(String osName) {
                this.osName = osName;
                return this;
            }

            /**
             * <p>The version of the operating system. This value is not returned currently.</p>
             * 
             * <strong>example:</strong>
             * <p>7.9</p>
             */
            public Builder osVersion(String osVersion) {
                this.osVersion = osVersion;
                return this;
            }

            /**
             * <p>The process ID of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder pid(String pid) {
                this.pid = pid;
                return this;
            }

            /**
             * <p>The programming language used by the application. Valid values:</p>
             * <ul>
             * <li>java: Java.</li>
             * <li>nodejs: Node.js.</li>
             * <li>php: PHP.</li>
             * <li>python: Python.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>java</p>
             */
            public Builder raspType(String raspType) {
                this.raspType = raspType;
                return this;
            }

            /**
             * <p>The authorization status of the instance. Valid values:</p>
             * <ul>
             * <li>0: Authorized.</li>
             * <li>1: Unauthorized.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder saleValidity(Integer saleValidity) {
                this.saleValidity = saleValidity;
                return this;
            }

            /**
             * <p>The instance status. Valid values:</p>
             * <ul>
             * <li>online: Online.</li>
             * <li>offline: Offline.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>online</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            public Instances build() {
                return new Instances(this);
            } 

        } 

    }
}
