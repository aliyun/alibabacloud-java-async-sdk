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
 * {@link DescribeSasAttachRecordsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSasAttachRecordsResponseBody</p>
 */
public class DescribeSasAttachRecordsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessList")
    private java.util.List<AccessList> accessList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private DescribeSasAttachRecordsResponseBody(Builder builder) {
        this.accessList = builder.accessList;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSasAttachRecordsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessList
     */
    public java.util.List<AccessList> getAccessList() {
        return this.accessList;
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
        private java.util.List<AccessList> accessList; 
        private String requestId; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(DescribeSasAttachRecordsResponseBody model) {
            this.accessList = model.accessList;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of RASP probe access records, which can include host or SAE application access records.</p>
         */
        public Builder accessList(java.util.List<AccessList> accessList) {
            this.accessList = accessList;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>DF0B5683-6BD3-5FDC-AC67-774F8414DF0A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of access records. When SAE records are involved, the filtering and merging rules for the list and count are not completely consistent. This value is not guaranteed to be equal to the total number of records counted according to the list rules.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeSasAttachRecordsResponseBody build() {
            return new DescribeSasAttachRecordsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSasAttachRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSasAttachRecordsResponseBody</p>
     */
    public static class AccessList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllAttachNum")
        private Long allAttachNum;

        @com.aliyun.core.annotation.NameInMap("AssetType")
        private String assetType;

        @com.aliyun.core.annotation.NameInMap("AttachRegionId")
        private String attachRegionId;

        @com.aliyun.core.annotation.NameInMap("AttachState")
        private Long attachState;

        @com.aliyun.core.annotation.NameInMap("AttachSwitch")
        private String attachSwitch;

        @com.aliyun.core.annotation.NameInMap("InstallMsg")
        private String installMsg;

        @com.aliyun.core.annotation.NameInMap("InstallState")
        private Long installState;

        @com.aliyun.core.annotation.NameInMap("InstanceName")
        private String instanceName;

        @com.aliyun.core.annotation.NameInMap("InternetIp")
        private String internetIp;

        @com.aliyun.core.annotation.NameInMap("IntranetIp")
        private String intranetIp;

        @com.aliyun.core.annotation.NameInMap("SuccessAttachNum")
        private Long successAttachNum;

        @com.aliyun.core.annotation.NameInMap("TargetId")
        private String targetId;

        @com.aliyun.core.annotation.NameInMap("VendorName")
        private String vendorName;

        private AccessList(Builder builder) {
            this.allAttachNum = builder.allAttachNum;
            this.assetType = builder.assetType;
            this.attachRegionId = builder.attachRegionId;
            this.attachState = builder.attachState;
            this.attachSwitch = builder.attachSwitch;
            this.installMsg = builder.installMsg;
            this.installState = builder.installState;
            this.instanceName = builder.instanceName;
            this.internetIp = builder.internetIp;
            this.intranetIp = builder.intranetIp;
            this.successAttachNum = builder.successAttachNum;
            this.targetId = builder.targetId;
            this.vendorName = builder.vendorName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccessList create() {
            return builder().build();
        }

        /**
         * @return allAttachNum
         */
        public Long getAllAttachNum() {
            return this.allAttachNum;
        }

        /**
         * @return assetType
         */
        public String getAssetType() {
            return this.assetType;
        }

        /**
         * @return attachRegionId
         */
        public String getAttachRegionId() {
            return this.attachRegionId;
        }

        /**
         * @return attachState
         */
        public Long getAttachState() {
            return this.attachState;
        }

        /**
         * @return attachSwitch
         */
        public String getAttachSwitch() {
            return this.attachSwitch;
        }

        /**
         * @return installMsg
         */
        public String getInstallMsg() {
            return this.installMsg;
        }

        /**
         * @return installState
         */
        public Long getInstallState() {
            return this.installState;
        }

        /**
         * @return instanceName
         */
        public String getInstanceName() {
            return this.instanceName;
        }

        /**
         * @return internetIp
         */
        public String getInternetIp() {
            return this.internetIp;
        }

        /**
         * @return intranetIp
         */
        public String getIntranetIp() {
            return this.intranetIp;
        }

        /**
         * @return successAttachNum
         */
        public Long getSuccessAttachNum() {
            return this.successAttachNum;
        }

        /**
         * @return targetId
         */
        public String getTargetId() {
            return this.targetId;
        }

        /**
         * @return vendorName
         */
        public String getVendorName() {
            return this.vendorName;
        }

        public static final class Builder {
            private Long allAttachNum; 
            private String assetType; 
            private String attachRegionId; 
            private Long attachState; 
            private String attachSwitch; 
            private String installMsg; 
            private Long installState; 
            private String instanceName; 
            private String internetIp; 
            private String intranetIp; 
            private Long successAttachNum; 
            private String targetId; 
            private String vendorName; 

            private Builder() {
            } 

            private Builder(AccessList model) {
                this.allAttachNum = model.allAttachNum;
                this.assetType = model.assetType;
                this.attachRegionId = model.attachRegionId;
                this.attachState = model.attachState;
                this.attachSwitch = model.attachSwitch;
                this.installMsg = model.installMsg;
                this.installState = model.installState;
                this.instanceName = model.instanceName;
                this.internetIp = model.internetIp;
                this.intranetIp = model.intranetIp;
                this.successAttachNum = model.successAttachNum;
                this.targetId = model.targetId;
                this.vendorName = model.vendorName;
            } 

            /**
             * <p>The total number of accessed assets.</p>
             * 
             * <strong>example:</strong>
             * <p>1001</p>
             */
            public Builder allAttachNum(Long allAttachNum) {
                this.allAttachNum = allAttachNum;
                return this;
            }

            /**
             * <p>The type of the accessed asset. Valid values:</p>
             * <ul>
             * <li>host: Host.</li>
             * <li>sae: SAE application.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>host</p>
             */
            public Builder assetType(String assetType) {
                this.assetType = assetType;
                return this;
            }

            /**
             * <p>The region ID of the accessed asset.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder attachRegionId(String attachRegionId) {
                this.attachRegionId = attachRegionId;
                return this;
            }

            /**
             * <p>The accessed state of the RASP probe. Valid values:</p>
             * <ul>
             * <li>0: All accessed.</li>
             * <li>1: Partially accessed.</li>
             * <li>2: Access failed.</li>
             * <li>3: Accessing.</li>
             * <li>4: Not accessed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder attachState(Long attachState) {
                this.attachState = attachState;
                return this;
            }

            /**
             * <p>The RASP probe access switch. Valid values:</p>
             * <ul>
             * <li>ON: Enabled.</li>
             * <li>OFF: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ON</p>
             */
            public Builder attachSwitch(String attachSwitch) {
                this.attachSwitch = attachSwitch;
                return this;
            }

            /**
             * <p>The RASP probe installation message.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder installMsg(String installMsg) {
                this.installMsg = installMsg;
                return this;
            }

            /**
             * <p>The RASP probe installation status. Valid values:</p>
             * <ul>
             * <li>0: Installation succeeded.</li>
             * <li>1: Installing.</li>
             * <li>2: Installation failed.</li>
             * <li>3: Installation timed out.</li>
             * <li>4: Uninstallation succeeded.</li>
             * <li>5: Uninstalling.</li>
             * <li>6: Uninstallation failed.</li>
             * <li>7: Uninstallation timed out.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder installState(Long installState) {
                this.installState = installState;
                return this;
            }

            /**
             * <p>The instance name.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs-arm</p>
             */
            public Builder instanceName(String instanceName) {
                this.instanceName = instanceName;
                return this;
            }

            /**
             * <p>The public IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>158.162.6.9</p>
             */
            public Builder internetIp(String internetIp) {
                this.internetIp = internetIp;
                return this;
            }

            /**
             * <p>The private IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>120.0.0.1</p>
             */
            public Builder intranetIp(String intranetIp) {
                this.intranetIp = intranetIp;
                return this;
            }

            /**
             * <p>The number of successfully accessed assets.</p>
             * 
             * <strong>example:</strong>
             * <p>998</p>
             */
            public Builder successAttachNum(Long successAttachNum) {
                this.successAttachNum = successAttachNum;
                return this;
            }

            /**
             * <p>The target ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1001</p>
             */
            public Builder targetId(String targetId) {
                this.targetId = targetId;
                return this;
            }

            /**
             * <p>The name of the vendor to which the asset belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>ALIYUN</p>
             */
            public Builder vendorName(String vendorName) {
                this.vendorName = vendorName;
                return this;
            }

            public AccessList build() {
                return new AccessList(this);
            } 

        } 

    }
}
