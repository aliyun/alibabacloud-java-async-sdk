// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.csas20230120.models;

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
 * {@link GetDeviceOnlineHeatmapResponseBody} extends {@link TeaModel}
 *
 * <p>GetDeviceOnlineHeatmapResponseBody</p>
 */
public class GetDeviceOnlineHeatmapResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DeviceOnlineDetails")
    private java.util.List<DeviceOnlineDetails> deviceOnlineDetails;

    @com.aliyun.core.annotation.NameInMap("DeviceOnlineHeatmap")
    private java.util.List<java.util.List<Long>> deviceOnlineHeatmap;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetDeviceOnlineHeatmapResponseBody(Builder builder) {
        this.deviceOnlineDetails = builder.deviceOnlineDetails;
        this.deviceOnlineHeatmap = builder.deviceOnlineHeatmap;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDeviceOnlineHeatmapResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return deviceOnlineDetails
     */
    public java.util.List<DeviceOnlineDetails> getDeviceOnlineDetails() {
        return this.deviceOnlineDetails;
    }

    /**
     * @return deviceOnlineHeatmap
     */
    public java.util.List<java.util.List<Long>> getDeviceOnlineHeatmap() {
        return this.deviceOnlineHeatmap;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<DeviceOnlineDetails> deviceOnlineDetails; 
        private java.util.List<java.util.List<Long>> deviceOnlineHeatmap; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetDeviceOnlineHeatmapResponseBody model) {
            this.deviceOnlineDetails = model.deviceOnlineDetails;
            this.deviceOnlineHeatmap = model.deviceOnlineHeatmap;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The minute-level heartbeat details of the user endpoint device, sorted in ascending order by minute timestamp. A maximum of one record is retained per minute for the same device. Some online minutes may only have heatmap ticks without heartbeat details. An empty array is returned if no heartbeat details exist within the query range.</p>
         */
        public Builder deviceOnlineDetails(java.util.List<DeviceOnlineDetails> deviceOnlineDetails) {
            this.deviceOnlineDetails = deviceOnlineDetails;
            return this;
        }

        /**
         * <p>The distribution of online periods.</p>
         */
        public Builder deviceOnlineHeatmap(java.util.List<java.util.List<Long>> deviceOnlineHeatmap) {
            this.deviceOnlineHeatmap = deviceOnlineHeatmap;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>D6707286-A50E-57B1-B2CF-EFAC59E850D8</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetDeviceOnlineHeatmapResponseBody build() {
            return new GetDeviceOnlineHeatmapResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetDeviceOnlineHeatmapResponseBody} extends {@link TeaModel}
     *
     * <p>GetDeviceOnlineHeatmapResponseBody</p>
     */
    public static class DeviceOnlineDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AppStatus")
        private String appStatus;

        @com.aliyun.core.annotation.NameInMap("AppVersion")
        private String appVersion;

        @com.aliyun.core.annotation.NameInMap("AutoLoginStatus")
        private String autoLoginStatus;

        @com.aliyun.core.annotation.NameInMap("DevTag")
        private String devTag;

        @com.aliyun.core.annotation.NameInMap("DevType")
        private String devType;

        @com.aliyun.core.annotation.NameInMap("DlpStatus")
        private String dlpStatus;

        @com.aliyun.core.annotation.NameInMap("EdrStatus")
        private String edrStatus;

        @com.aliyun.core.annotation.NameInMap("Hostname")
        private String hostname;

        @com.aliyun.core.annotation.NameInMap("IaStatus")
        private String iaStatus;

        @com.aliyun.core.annotation.NameInMap("MinuteTs")
        private Long minuteTs;

        @com.aliyun.core.annotation.NameInMap("NacStatus")
        private String nacStatus;

        @com.aliyun.core.annotation.NameInMap("PaStatus")
        private String paStatus;

        @com.aliyun.core.annotation.NameInMap("SaseUserId")
        private String saseUserId;

        @com.aliyun.core.annotation.NameInMap("UsedCpu")
        private Double usedCpu;

        @com.aliyun.core.annotation.NameInMap("UsedMemory")
        private Double usedMemory;

        @com.aliyun.core.annotation.NameInMap("Username")
        private String username;

        private DeviceOnlineDetails(Builder builder) {
            this.appStatus = builder.appStatus;
            this.appVersion = builder.appVersion;
            this.autoLoginStatus = builder.autoLoginStatus;
            this.devTag = builder.devTag;
            this.devType = builder.devType;
            this.dlpStatus = builder.dlpStatus;
            this.edrStatus = builder.edrStatus;
            this.hostname = builder.hostname;
            this.iaStatus = builder.iaStatus;
            this.minuteTs = builder.minuteTs;
            this.nacStatus = builder.nacStatus;
            this.paStatus = builder.paStatus;
            this.saseUserId = builder.saseUserId;
            this.usedCpu = builder.usedCpu;
            this.usedMemory = builder.usedMemory;
            this.username = builder.username;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DeviceOnlineDetails create() {
            return builder().build();
        }

        /**
         * @return appStatus
         */
        public String getAppStatus() {
            return this.appStatus;
        }

        /**
         * @return appVersion
         */
        public String getAppVersion() {
            return this.appVersion;
        }

        /**
         * @return autoLoginStatus
         */
        public String getAutoLoginStatus() {
            return this.autoLoginStatus;
        }

        /**
         * @return devTag
         */
        public String getDevTag() {
            return this.devTag;
        }

        /**
         * @return devType
         */
        public String getDevType() {
            return this.devType;
        }

        /**
         * @return dlpStatus
         */
        public String getDlpStatus() {
            return this.dlpStatus;
        }

        /**
         * @return edrStatus
         */
        public String getEdrStatus() {
            return this.edrStatus;
        }

        /**
         * @return hostname
         */
        public String getHostname() {
            return this.hostname;
        }

        /**
         * @return iaStatus
         */
        public String getIaStatus() {
            return this.iaStatus;
        }

        /**
         * @return minuteTs
         */
        public Long getMinuteTs() {
            return this.minuteTs;
        }

        /**
         * @return nacStatus
         */
        public String getNacStatus() {
            return this.nacStatus;
        }

        /**
         * @return paStatus
         */
        public String getPaStatus() {
            return this.paStatus;
        }

        /**
         * @return saseUserId
         */
        public String getSaseUserId() {
            return this.saseUserId;
        }

        /**
         * @return usedCpu
         */
        public Double getUsedCpu() {
            return this.usedCpu;
        }

        /**
         * @return usedMemory
         */
        public Double getUsedMemory() {
            return this.usedMemory;
        }

        /**
         * @return username
         */
        public String getUsername() {
            return this.username;
        }

        public static final class Builder {
            private String appStatus; 
            private String appVersion; 
            private String autoLoginStatus; 
            private String devTag; 
            private String devType; 
            private String dlpStatus; 
            private String edrStatus; 
            private String hostname; 
            private String iaStatus; 
            private Long minuteTs; 
            private String nacStatus; 
            private String paStatus; 
            private String saseUserId; 
            private Double usedCpu; 
            private Double usedMemory; 
            private String username; 

            private Builder() {
            } 

            private Builder(DeviceOnlineDetails model) {
                this.appStatus = model.appStatus;
                this.appVersion = model.appVersion;
                this.autoLoginStatus = model.autoLoginStatus;
                this.devTag = model.devTag;
                this.devType = model.devType;
                this.dlpStatus = model.dlpStatus;
                this.edrStatus = model.edrStatus;
                this.hostname = model.hostname;
                this.iaStatus = model.iaStatus;
                this.minuteTs = model.minuteTs;
                this.nacStatus = model.nacStatus;
                this.paStatus = model.paStatus;
                this.saseUserId = model.saseUserId;
                this.usedCpu = model.usedCpu;
                this.usedMemory = model.usedMemory;
                this.username = model.username;
            } 

            /**
             * <p>The status of the endpoint client. Valid values:</p>
             * <ul>
             * <li><strong>Online</strong>: The client is online.</li>
             * <li><strong>Offline</strong>: The client is offline.
             * The online tick for the device in the heatmap may still be present when a device heartbeat is received.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Online</p>
             */
            public Builder appStatus(String appStatus) {
                this.appStatus = appStatus;
                return this;
            }

            /**
             * <p>The version number of the SASE endpoint client.</p>
             * 
             * <strong>example:</strong>
             * <p>4.8.0</p>
             */
            public Builder appVersion(String appVersion) {
                this.appVersion = appVersion;
                return this;
            }

            /**
             * <p>The status of the client auto-login feature. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: In effect.</li>
             * <li><strong>Disabled</strong>: Not in effect.</li>
             * <li><strong>Unprovisioned</strong>: Not provisioned.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Disabled</p>
             */
            public Builder autoLoginStatus(String autoLoginStatus) {
                this.autoLoginStatus = autoLoginStatus;
                return this;
            }

            /**
             * <p>The ID of the user endpoint device associated with the heartbeat for the minute.</p>
             * 
             * <strong>example:</strong>
             * <p>2987b3e0-8108-2f99-4d18-3b4f1c1****</p>
             */
            public Builder devTag(String devTag) {
                this.devTag = devTag;
                return this;
            }

            /**
             * <p>The operating system type of the user endpoint device.</p>
             * 
             * <strong>example:</strong>
             * <p>windows</p>
             */
            public Builder devType(String devType) {
                this.devType = devType;
                return this;
            }

            /**
             * <p>The status of the data loss prevention (DLP) feature. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: In effect.</li>
             * <li><strong>Disabled</strong>: Not in effect.</li>
             * <li><strong>Unprovisioned</strong>: Not provisioned.</li>
             * <li><strong>Unauthorized</strong>: Not authorized.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Enabled</p>
             */
            public Builder dlpStatus(String dlpStatus) {
                this.dlpStatus = dlpStatus;
                return this;
            }

            /**
             * <p>The status of the anti-intrusion feature. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: In effect.</li>
             * <li><strong>Disabled</strong>: Not in effect. This value is also returned when the online status of endpoint protection cannot be obtained.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Disabled</p>
             */
            public Builder edrStatus(String edrStatus) {
                this.edrStatus = edrStatus;
                return this;
            }

            /**
             * <p>The hostname of the user endpoint device.</p>
             * 
             * <strong>example:</strong>
             * <p>DESKTOP-01</p>
             */
            public Builder hostname(String hostname) {
                this.hostname = hostname;
                return this;
            }

            /**
             * <p>The status of the Internet access feature. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: In effect.</li>
             * <li><strong>Disabled</strong>: Not in effect.</li>
             * <li><strong>Unprovisioned</strong>: Not provisioned.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Disabled</p>
             */
            public Builder iaStatus(String iaStatus) {
                this.iaStatus = iaStatus;
                return this;
            }

            /**
             * <p>The UNIX millisecond timestamp of the start of the minute. Online records are grouped into the query date based on UTC+8.</p>
             * 
             * <strong>example:</strong>
             * <p>1786239000000</p>
             */
            public Builder minuteTs(Long minuteTs) {
                this.minuteTs = minuteTs;
                return this;
            }

            /**
             * <p>The status of the network access control (NAC) feature. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: In effect.</li>
             * <li><strong>Disabled</strong>: Not in effect.</li>
             * <li><strong>Unprovisioned</strong>: Not provisioned.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Enabled</p>
             */
            public Builder nacStatus(String nacStatus) {
                this.nacStatus = nacStatus;
                return this;
            }

            /**
             * <p>The status of the private network access feature. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: In effect.</li>
             * <li><strong>Disabled</strong>: Not in effect.</li>
             * <li><strong>Unprovisioned</strong>: Not provisioned.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Enabled</p>
             */
            public Builder paStatus(String paStatus) {
                this.paStatus = paStatus;
                return this;
            }

            /**
             * <p>The ID of the SASE user associated with the heartbeat for the minute.</p>
             * 
             * <strong>example:</strong>
             * <p>su_e8f218fb171edd167c2ad917d21f53148bdefc510ca1f3c3cc0249d3643d****</p>
             */
            public Builder saseUserId(String saseUserId) {
                this.saseUserId = saseUserId;
                return this;
            }

            /**
             * <p>The CPU utilization, represented as a decimal from 0 to 1, with up to four decimal places. For example, 0.1429 indicates 14.29%. No value is available if no valid proportion is collected.</p>
             * 
             * <strong>example:</strong>
             * <p>0.1429</p>
             */
            public Builder usedCpu(Double usedCpu) {
                this.usedCpu = usedCpu;
                return this;
            }

            /**
             * <p>The memory utilization, represented as a decimal from 0 to 1, with up to four decimal places. For example, 0.5313 indicates 53.13%. No value is available if no valid proportion is collected.</p>
             * 
             * <strong>example:</strong>
             * <p>0.5313</p>
             */
            public Builder usedMemory(Double usedMemory) {
                this.usedMemory = usedMemory;
                return this;
            }

            /**
             * <p>The username associated with the heartbeat for the minute.</p>
             * 
             * <strong>example:</strong>
             * <p>Mr. Wang</p>
             */
            public Builder username(String username) {
                this.username = username;
                return this;
            }

            public DeviceOnlineDetails build() {
                return new DeviceOnlineDetails(this);
            } 

        } 

    }
}
