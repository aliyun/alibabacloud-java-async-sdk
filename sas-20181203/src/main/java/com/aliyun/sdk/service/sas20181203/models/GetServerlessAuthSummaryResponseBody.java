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
 * {@link GetServerlessAuthSummaryResponseBody} extends {@link TeaModel}
 *
 * <p>GetServerlessAuthSummaryResponseBody</p>
 */
public class GetServerlessAuthSummaryResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetServerlessAuthSummaryResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetServerlessAuthSummaryResponseBody create() {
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetServerlessAuthSummaryResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The returned data details.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>F8B6F758-BCD4-597A-8A2C-DA5A552C****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the API call was successful. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Successful.</li>
         * <li><strong>false</strong>: Failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetServerlessAuthSummaryResponseBody build() {
            return new GetServerlessAuthSummaryResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetServerlessAuthSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>GetServerlessAuthSummaryResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AutoBind")
        private Integer autoBind;

        @com.aliyun.core.annotation.NameInMap("HasPreBindSetting")
        private Boolean hasPreBindSetting;

        @com.aliyun.core.annotation.NameInMap("IsPostPaid")
        private Boolean isPostPaid;

        @com.aliyun.core.annotation.NameInMap("IsServerlessPostPaidValid")
        private Boolean isServerlessPostPaidValid;

        @com.aliyun.core.annotation.NameInMap("PostPaidModuleSwitch")
        private String postPaidModuleSwitch;

        @com.aliyun.core.annotation.NameInMap("PostPaidOpenTime")
        private Long postPaidOpenTime;

        @com.aliyun.core.annotation.NameInMap("PostPaidStatus")
        private Integer postPaidStatus;

        @com.aliyun.core.annotation.NameInMap("PostpaidInstanceId")
        private String postpaidInstanceId;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("TotalBindAppCount")
        private Integer totalBindAppCount;

        @com.aliyun.core.annotation.NameInMap("TotalBindCoreCount")
        private Integer totalBindCoreCount;

        @com.aliyun.core.annotation.NameInMap("TotalBindInstanceCount")
        private Integer totalBindInstanceCount;

        @com.aliyun.core.annotation.NameInMap("TotalUnBindAppCount")
        private Integer totalUnBindAppCount;

        @com.aliyun.core.annotation.NameInMap("TotalUnBindCoreCount")
        private Integer totalUnBindCoreCount;

        @com.aliyun.core.annotation.NameInMap("TotalUnBindInstanceCount")
        private Integer totalUnBindInstanceCount;

        private Data(Builder builder) {
            this.autoBind = builder.autoBind;
            this.hasPreBindSetting = builder.hasPreBindSetting;
            this.isPostPaid = builder.isPostPaid;
            this.isServerlessPostPaidValid = builder.isServerlessPostPaidValid;
            this.postPaidModuleSwitch = builder.postPaidModuleSwitch;
            this.postPaidOpenTime = builder.postPaidOpenTime;
            this.postPaidStatus = builder.postPaidStatus;
            this.postpaidInstanceId = builder.postpaidInstanceId;
            this.regionId = builder.regionId;
            this.totalBindAppCount = builder.totalBindAppCount;
            this.totalBindCoreCount = builder.totalBindCoreCount;
            this.totalBindInstanceCount = builder.totalBindInstanceCount;
            this.totalUnBindAppCount = builder.totalUnBindAppCount;
            this.totalUnBindCoreCount = builder.totalUnBindCoreCount;
            this.totalUnBindInstanceCount = builder.totalUnBindInstanceCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return autoBind
         */
        public Integer getAutoBind() {
            return this.autoBind;
        }

        /**
         * @return hasPreBindSetting
         */
        public Boolean getHasPreBindSetting() {
            return this.hasPreBindSetting;
        }

        /**
         * @return isPostPaid
         */
        public Boolean getIsPostPaid() {
            return this.isPostPaid;
        }

        /**
         * @return isServerlessPostPaidValid
         */
        public Boolean getIsServerlessPostPaidValid() {
            return this.isServerlessPostPaidValid;
        }

        /**
         * @return postPaidModuleSwitch
         */
        public String getPostPaidModuleSwitch() {
            return this.postPaidModuleSwitch;
        }

        /**
         * @return postPaidOpenTime
         */
        public Long getPostPaidOpenTime() {
            return this.postPaidOpenTime;
        }

        /**
         * @return postPaidStatus
         */
        public Integer getPostPaidStatus() {
            return this.postPaidStatus;
        }

        /**
         * @return postpaidInstanceId
         */
        public String getPostpaidInstanceId() {
            return this.postpaidInstanceId;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return totalBindAppCount
         */
        public Integer getTotalBindAppCount() {
            return this.totalBindAppCount;
        }

        /**
         * @return totalBindCoreCount
         */
        public Integer getTotalBindCoreCount() {
            return this.totalBindCoreCount;
        }

        /**
         * @return totalBindInstanceCount
         */
        public Integer getTotalBindInstanceCount() {
            return this.totalBindInstanceCount;
        }

        /**
         * @return totalUnBindAppCount
         */
        public Integer getTotalUnBindAppCount() {
            return this.totalUnBindAppCount;
        }

        /**
         * @return totalUnBindCoreCount
         */
        public Integer getTotalUnBindCoreCount() {
            return this.totalUnBindCoreCount;
        }

        /**
         * @return totalUnBindInstanceCount
         */
        public Integer getTotalUnBindInstanceCount() {
            return this.totalUnBindInstanceCount;
        }

        public static final class Builder {
            private Integer autoBind; 
            private Boolean hasPreBindSetting; 
            private Boolean isPostPaid; 
            private Boolean isServerlessPostPaidValid; 
            private String postPaidModuleSwitch; 
            private Long postPaidOpenTime; 
            private Integer postPaidStatus; 
            private String postpaidInstanceId; 
            private String regionId; 
            private Integer totalBindAppCount; 
            private Integer totalBindCoreCount; 
            private Integer totalBindInstanceCount; 
            private Integer totalUnBindAppCount; 
            private Integer totalUnBindCoreCount; 
            private Integer totalUnBindInstanceCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.autoBind = model.autoBind;
                this.hasPreBindSetting = model.hasPreBindSetting;
                this.isPostPaid = model.isPostPaid;
                this.isServerlessPostPaidValid = model.isServerlessPostPaidValid;
                this.postPaidModuleSwitch = model.postPaidModuleSwitch;
                this.postPaidOpenTime = model.postPaidOpenTime;
                this.postPaidStatus = model.postPaidStatus;
                this.postpaidInstanceId = model.postpaidInstanceId;
                this.regionId = model.regionId;
                this.totalBindAppCount = model.totalBindAppCount;
                this.totalBindCoreCount = model.totalBindCoreCount;
                this.totalBindInstanceCount = model.totalBindInstanceCount;
                this.totalUnBindAppCount = model.totalUnBindAppCount;
                this.totalUnBindCoreCount = model.totalUnBindCoreCount;
                this.totalUnBindInstanceCount = model.totalUnBindInstanceCount;
            } 

            /**
             * <p>Specifies whether automatic binding is enabled. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Disabled.</li>
             * <li><strong>1</strong>: Enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder autoBind(Integer autoBind) {
                this.autoBind = autoBind;
                return this;
            }

            /**
             * <p>Specifies whether pre-bound asset configurations exist. Pre-binding refers to the asset binding configurations selected in advance during purchase. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Does not exist.</li>
             * <li><strong>1</strong>: Exists.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder hasPreBindSetting(Boolean hasPreBindSetting) {
                this.hasPreBindSetting = hasPreBindSetting;
                return this;
            }

            /**
             * <p>Specifies whether the instance is a pay-as-you-go instance. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: Yes.</li>
             * <li><strong>false</strong>: No.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPostPaid(Boolean isPostPaid) {
                this.isPostPaid = isPostPaid;
                return this;
            }

            /**
             * <p>The pay-as-you-go status of Serverless. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: Active.</li>
             * <li><strong>false</strong>: Inactive.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isServerlessPostPaidValid(Boolean isServerlessPostPaidValid) {
                this.isServerlessPostPaidValid = isServerlessPostPaidValid;
                return this;
            }

            /**
             * <p>The pay-as-you-go module switch. Valid values:</p>
             * <ul>
             * <li><strong>VUL</strong>: Vulnerability fixing module.</li>
             * <li><strong>CSPM</strong>: Cloud Security Posture Management (CSPM) module.</li>
             * <li><strong>AGENTLESS</strong>: Agentless detection module.</li>
             * <li><strong>SERVERLESS</strong>: Serverless security module.</li>
             * <li><strong>CTDR</strong>: Cloud Threat Detection and Response (CTDR) module.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SERVERLESS</p>
             */
            public Builder postPaidModuleSwitch(String postPaidModuleSwitch) {
                this.postPaidModuleSwitch = postPaidModuleSwitch;
                return this;
            }

            /**
             * <p>The time when the pay-as-you-go billing method was activated. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1655432638000</p>
             */
            public Builder postPaidOpenTime(Long postPaidOpenTime) {
                this.postPaidOpenTime = postPaidOpenTime;
                return this;
            }

            /**
             * <p>The pay-as-you-go instance status. Valid values:</p>
             * <ul>
             * <li><strong>1</strong>: Active.</li>
             * <li><strong>2</strong>: Stopped due to overdue payment.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder postPaidStatus(Integer postPaidStatus) {
                this.postPaidStatus = postPaidStatus;
                return this;
            }

            /**
             * <p>The pay-as-you-go instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>sas-postpay-**</p>
             */
            public Builder postpaidInstanceId(String postpaidInstanceId) {
                this.postpaidInstanceId = postpaidInstanceId;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The total number of bound applications.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder totalBindAppCount(Integer totalBindAppCount) {
                this.totalBindAppCount = totalBindAppCount;
                return this;
            }

            /**
             * <p>The total number of bound cores.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder totalBindCoreCount(Integer totalBindCoreCount) {
                this.totalBindCoreCount = totalBindCoreCount;
                return this;
            }

            /**
             * <p>The total number of bound instances.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder totalBindInstanceCount(Integer totalBindInstanceCount) {
                this.totalBindInstanceCount = totalBindInstanceCount;
                return this;
            }

            /**
             * <p>The total number of unbound applications.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder totalUnBindAppCount(Integer totalUnBindAppCount) {
                this.totalUnBindAppCount = totalUnBindAppCount;
                return this;
            }

            /**
             * <p>The total number of unbound cores.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder totalUnBindCoreCount(Integer totalUnBindCoreCount) {
                this.totalUnBindCoreCount = totalUnBindCoreCount;
                return this;
            }

            /**
             * <p>The total number of unbound instances.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder totalUnBindInstanceCount(Integer totalUnBindInstanceCount) {
                this.totalUnBindInstanceCount = totalUnBindInstanceCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
