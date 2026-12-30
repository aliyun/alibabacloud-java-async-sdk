// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link UpdateMultiUserInstancesRequest} extends {@link RequestModel}
 *
 * <p>UpdateMultiUserInstancesRequest</p>
 */
public class UpdateMultiUserInstancesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MemberInstances")
    private java.util.List<MemberInstances> memberInstances;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private UpdateMultiUserInstancesRequest(Builder builder) {
        super(builder);
        this.memberInstances = builder.memberInstances;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateMultiUserInstancesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return memberInstances
     */
    public java.util.List<MemberInstances> getMemberInstances() {
        return this.memberInstances;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<UpdateMultiUserInstancesRequest, Builder> {
        private java.util.List<MemberInstances> memberInstances; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateMultiUserInstancesRequest request) {
            super(request);
            this.memberInstances = request.memberInstances;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>The member instances.</p>
         */
        public Builder memberInstances(java.util.List<MemberInstances> memberInstances) {
            this.putQueryParameter("MemberInstances", memberInstances);
            this.memberInstances = memberInstances;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        @Override
        public UpdateMultiUserInstancesRequest build() {
            return new UpdateMultiUserInstancesRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateMultiUserInstancesRequest} extends {@link TeaModel}
     *
     * <p>UpdateMultiUserInstancesRequest</p>
     */
    public static class VersionSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CoreCount")
        private Long coreCount;

        @com.aliyun.core.annotation.NameInMap("EcsCount")
        private Long ecsCount;

        @com.aliyun.core.annotation.NameInMap("Version")
        private Integer version;

        private VersionSummary(Builder builder) {
            this.coreCount = builder.coreCount;
            this.ecsCount = builder.ecsCount;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VersionSummary create() {
            return builder().build();
        }

        /**
         * @return coreCount
         */
        public Long getCoreCount() {
            return this.coreCount;
        }

        /**
         * @return ecsCount
         */
        public Long getEcsCount() {
            return this.ecsCount;
        }

        /**
         * @return version
         */
        public Integer getVersion() {
            return this.version;
        }

        public static final class Builder {
            private Long coreCount; 
            private Long ecsCount; 
            private Integer version; 

            private Builder() {
            } 

            private Builder(VersionSummary model) {
                this.coreCount = model.coreCount;
                this.ecsCount = model.ecsCount;
                this.version = model.version;
            } 

            /**
             * <p>The number of authorized cores allocated to the member.</p>
             * 
             * <strong>example:</strong>
             * <p>6</p>
             */
            public Builder coreCount(Long coreCount) {
                this.coreCount = coreCount;
                return this;
            }

            /**
             * <p>The number of authorized instances allocated to the member.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder ecsCount(Long ecsCount) {
                this.ecsCount = ecsCount;
                return this;
            }

            /**
             * <p>The Security Center edition of the member accounts. Valid values:  </p>
             * <ul>
             * <li><strong>1</strong>: Free Edition </li>
             * <li><strong>3</strong>: Enterprise Edition</li>
             * <li><strong>5</strong>: Premium Edition</li>
             * <li><strong>6</strong>: Anti-virus Edition    </li>
             * <li><strong>7</strong>: Ultimate Edition   </li>
             * <li><strong>8</strong>: Multiple editions   </li>
             * <li><strong>10</strong>: Value-added services only</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder version(Integer version) {
                this.version = version;
                return this;
            }

            public VersionSummary build() {
                return new VersionSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateMultiUserInstancesRequest} extends {@link TeaModel}
     *
     * <p>UpdateMultiUserInstancesRequest</p>
     */
    public static class MemberInstances extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AliUid")
        private Long aliUid;

        @com.aliyun.core.annotation.NameInMap("AntiRansomwareCapacity")
        private Long antiRansomwareCapacity;

        @com.aliyun.core.annotation.NameInMap("ChargeType")
        private String chargeType;

        @com.aliyun.core.annotation.NameInMap("CspmCapacity")
        private Long cspmCapacity;

        @com.aliyun.core.annotation.NameInMap("CspmInstanceCapacity")
        private Long cspmInstanceCapacity;

        @com.aliyun.core.annotation.NameInMap("HoneypotCapacity")
        private Long honeypotCapacity;

        @com.aliyun.core.annotation.NameInMap("ImageScanCapacity")
        private Long imageScanCapacity;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("OptType")
        private String optType;

        @com.aliyun.core.annotation.NameInMap("OrderId")
        private Long orderId;

        @com.aliyun.core.annotation.NameInMap("RaspCapacity")
        private Long raspCapacity;

        @com.aliyun.core.annotation.NameInMap("SdkCapacity")
        private Long sdkCapacity;

        @com.aliyun.core.annotation.NameInMap("SlsCapacity")
        private Long slsCapacity;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("ThreatAnalysisCapacity")
        private Long threatAnalysisCapacity;

        @com.aliyun.core.annotation.NameInMap("ThreatAnalysisFlow")
        private Long threatAnalysisFlow;

        @com.aliyun.core.annotation.NameInMap("Version")
        private String version;

        @com.aliyun.core.annotation.NameInMap("VersionSummary")
        private java.util.List<VersionSummary> versionSummary;

        @com.aliyun.core.annotation.NameInMap("WebLockCapacity")
        private Long webLockCapacity;

        private MemberInstances(Builder builder) {
            this.aliUid = builder.aliUid;
            this.antiRansomwareCapacity = builder.antiRansomwareCapacity;
            this.chargeType = builder.chargeType;
            this.cspmCapacity = builder.cspmCapacity;
            this.cspmInstanceCapacity = builder.cspmInstanceCapacity;
            this.honeypotCapacity = builder.honeypotCapacity;
            this.imageScanCapacity = builder.imageScanCapacity;
            this.instanceId = builder.instanceId;
            this.optType = builder.optType;
            this.orderId = builder.orderId;
            this.raspCapacity = builder.raspCapacity;
            this.sdkCapacity = builder.sdkCapacity;
            this.slsCapacity = builder.slsCapacity;
            this.status = builder.status;
            this.threatAnalysisCapacity = builder.threatAnalysisCapacity;
            this.threatAnalysisFlow = builder.threatAnalysisFlow;
            this.version = builder.version;
            this.versionSummary = builder.versionSummary;
            this.webLockCapacity = builder.webLockCapacity;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MemberInstances create() {
            return builder().build();
        }

        /**
         * @return aliUid
         */
        public Long getAliUid() {
            return this.aliUid;
        }

        /**
         * @return antiRansomwareCapacity
         */
        public Long getAntiRansomwareCapacity() {
            return this.antiRansomwareCapacity;
        }

        /**
         * @return chargeType
         */
        public String getChargeType() {
            return this.chargeType;
        }

        /**
         * @return cspmCapacity
         */
        public Long getCspmCapacity() {
            return this.cspmCapacity;
        }

        /**
         * @return cspmInstanceCapacity
         */
        public Long getCspmInstanceCapacity() {
            return this.cspmInstanceCapacity;
        }

        /**
         * @return honeypotCapacity
         */
        public Long getHoneypotCapacity() {
            return this.honeypotCapacity;
        }

        /**
         * @return imageScanCapacity
         */
        public Long getImageScanCapacity() {
            return this.imageScanCapacity;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return optType
         */
        public String getOptType() {
            return this.optType;
        }

        /**
         * @return orderId
         */
        public Long getOrderId() {
            return this.orderId;
        }

        /**
         * @return raspCapacity
         */
        public Long getRaspCapacity() {
            return this.raspCapacity;
        }

        /**
         * @return sdkCapacity
         */
        public Long getSdkCapacity() {
            return this.sdkCapacity;
        }

        /**
         * @return slsCapacity
         */
        public Long getSlsCapacity() {
            return this.slsCapacity;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return threatAnalysisCapacity
         */
        public Long getThreatAnalysisCapacity() {
            return this.threatAnalysisCapacity;
        }

        /**
         * @return threatAnalysisFlow
         */
        public Long getThreatAnalysisFlow() {
            return this.threatAnalysisFlow;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        /**
         * @return versionSummary
         */
        public java.util.List<VersionSummary> getVersionSummary() {
            return this.versionSummary;
        }

        /**
         * @return webLockCapacity
         */
        public Long getWebLockCapacity() {
            return this.webLockCapacity;
        }

        public static final class Builder {
            private Long aliUid; 
            private Long antiRansomwareCapacity; 
            private String chargeType; 
            private Long cspmCapacity; 
            private Long cspmInstanceCapacity; 
            private Long honeypotCapacity; 
            private Long imageScanCapacity; 
            private String instanceId; 
            private String optType; 
            private Long orderId; 
            private Long raspCapacity; 
            private Long sdkCapacity; 
            private Long slsCapacity; 
            private Integer status; 
            private Long threatAnalysisCapacity; 
            private Long threatAnalysisFlow; 
            private String version; 
            private java.util.List<VersionSummary> versionSummary; 
            private Long webLockCapacity; 

            private Builder() {
            } 

            private Builder(MemberInstances model) {
                this.aliUid = model.aliUid;
                this.antiRansomwareCapacity = model.antiRansomwareCapacity;
                this.chargeType = model.chargeType;
                this.cspmCapacity = model.cspmCapacity;
                this.cspmInstanceCapacity = model.cspmInstanceCapacity;
                this.honeypotCapacity = model.honeypotCapacity;
                this.imageScanCapacity = model.imageScanCapacity;
                this.instanceId = model.instanceId;
                this.optType = model.optType;
                this.orderId = model.orderId;
                this.raspCapacity = model.raspCapacity;
                this.sdkCapacity = model.sdkCapacity;
                this.slsCapacity = model.slsCapacity;
                this.status = model.status;
                this.threatAnalysisCapacity = model.threatAnalysisCapacity;
                this.threatAnalysisFlow = model.threatAnalysisFlow;
                this.version = model.version;
                this.versionSummary = model.versionSummary;
                this.webLockCapacity = model.webLockCapacity;
            } 

            /**
             * <p>The Alibaba Cloud account UID of the member.</p>
             * 
             * <strong>example:</strong>
             * <p>1766185894104675</p>
             */
            public Builder aliUid(Long aliUid) {
                this.aliUid = aliUid;
                return this;
            }

            /**
             * <p>The anti-ransomware capacity allocated to the member. Unit: GB.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder antiRansomwareCapacity(Long antiRansomwareCapacity) {
                this.antiRansomwareCapacity = antiRansomwareCapacity;
                return this;
            }

            /**
             * <p>The billing method. Valid values:</p>
             * <ul>
             * <li><strong>PREPAID</strong>: subscription</li>
             * <li><strong>POSTPAID</strong> (default): pay-as-you-go</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PREPAID</p>
             */
            public Builder chargeType(String chargeType) {
                this.chargeType = chargeType;
                return this;
            }

            /**
             * <p>The number of cloud platform configuration check scans allocated to the member. Unit: scans per month.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder cspmCapacity(Long cspmCapacity) {
                this.cspmCapacity = cspmCapacity;
                return this;
            }

            /**
             * <p>The number of cloud platform configuration check instance authorizations allocated to the member accounts.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder cspmInstanceCapacity(Long cspmInstanceCapacity) {
                this.cspmInstanceCapacity = cspmInstanceCapacity;
                return this;
            }

            /**
             * <p>The number of honeypot authorizations allocated to the member.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder honeypotCapacity(Long honeypotCapacity) {
                this.honeypotCapacity = honeypotCapacity;
                return this;
            }

            /**
             * <p>The number of image scan authorizations allocated to the member.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder imageScanCapacity(Long imageScanCapacity) {
                this.imageScanCapacity = imageScanCapacity;
                return this;
            }

            /**
             * <p>The instance ID of the Security Center purchased by the member accounts.</p>
             * 
             * <strong>example:</strong>
             * <p>sas-p0anpb26my69</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The operation type. Valid values:  </p>
             * <ul>
             * <li><strong>ADD</strong>: add </li>
             * <li><strong>CHANGE</strong>: change</li>
             * <li><strong>DEL</strong>: delete</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CHANGE</p>
             */
            public Builder optType(String optType) {
                this.optType = optType;
                return this;
            }

            /**
             * <p>The synthetic order ID pre-registered by the frontend for custom binding during new purchases. This is not a real transaction order ID. If you specify this parameter, the system uses it and skips the default binding. If you do not specify this parameter, the backend generates an ID and performs the default binding.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder orderId(Long orderId) {
                this.orderId = orderId;
                return this;
            }

            /**
             * <p>The application protection quota allocated to the member. Unit: quotas per month.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder raspCapacity(Long raspCapacity) {
                this.raspCapacity = raspCapacity;
                return this;
            }

            /**
             * <p>The number of malicious file detection SDK authorizations allocated to the member.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder sdkCapacity(Long sdkCapacity) {
                this.sdkCapacity = sdkCapacity;
                return this;
            }

            /**
             * <p>The log storage capacity allocated to the member. Unit: GB.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder slsCapacity(Long slsCapacity) {
                this.slsCapacity = slsCapacity;
                return this;
            }

            /**
             * <p>The instance status of the member accounts. Valid values:</p>
             * <ul>
             * <li><strong>1</strong>: valid</li>
             * <li><strong>2</strong>: invalid</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The threat analysis capacity allocated to the member. Unit: GB.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder threatAnalysisCapacity(Long threatAnalysisCapacity) {
                this.threatAnalysisCapacity = threatAnalysisCapacity;
                return this;
            }

            /**
             * <p>The log ingestion traffic for Cloud Threat Detection and Response allocated to the member. Unit: GB per day.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder threatAnalysisFlow(Long threatAnalysisFlow) {
                this.threatAnalysisFlow = threatAnalysisFlow;
                return this;
            }

            /**
             * <p>The Security Center edition to bind. Valid values:  </p>
             * <ul>
             * <li><strong>1</strong>: Free Edition </li>
             * <li><strong>3</strong>: Enterprise Edition</li>
             * <li><strong>5</strong>: Premium Edition</li>
             * <li><strong>6</strong>: Anti-virus Edition    </li>
             * <li><strong>7</strong>: Ultimate Edition</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>7</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            /**
             * <p>The authorization usage information of the member accounts.</p>
             */
            public Builder versionSummary(java.util.List<VersionSummary> versionSummary) {
                this.versionSummary = versionSummary;
                return this;
            }

            /**
             * <p>The number of web tamper-proofing authorizations allocated to the member.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder webLockCapacity(Long webLockCapacity) {
                this.webLockCapacity = webLockCapacity;
                return this;
            }

            public MemberInstances build() {
                return new MemberInstances(this);
            } 

        } 

    }
}
