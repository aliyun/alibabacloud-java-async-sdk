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
 * {@link ListDisasterRecoveryAzResponseBody} extends {@link TeaModel}
 *
 * <p>ListDisasterRecoveryAzResponseBody</p>
 */
public class ListDisasterRecoveryAzResponseBody extends TeaModel {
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

    private ListDisasterRecoveryAzResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDisasterRecoveryAzResponseBody create() {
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

        private Builder(ListDisasterRecoveryAzResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The query result of the zone-disaster recovery zones for the project.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code. This parameter is empty if the query is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>NO_PERMISSION</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message. This parameter is empty if the query is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>Access denied.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code in the response body. This parameter is empty if the query is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which can be used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>4C10A9B2-301D-4D8F-A772-7EC99C000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListDisasterRecoveryAzResponseBody build() {
            return new ListDisasterRecoveryAzResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListDisasterRecoveryAzResponseBody} extends {@link TeaModel}
     *
     * <p>ListDisasterRecoveryAzResponseBody</p>
     */
    public static class Status extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("computeAzStatus")
        private String computeAzStatus;

        @com.aliyun.core.annotation.NameInMap("storageAzStatus")
        private String storageAzStatus;

        private Status(Builder builder) {
            this.computeAzStatus = builder.computeAzStatus;
            this.storageAzStatus = builder.storageAzStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Status create() {
            return builder().build();
        }

        /**
         * @return computeAzStatus
         */
        public String getComputeAzStatus() {
            return this.computeAzStatus;
        }

        /**
         * @return storageAzStatus
         */
        public String getStorageAzStatus() {
            return this.storageAzStatus;
        }

        public static final class Builder {
            private String computeAzStatus; 
            private String storageAzStatus; 

            private Builder() {
            } 

            private Builder(Status model) {
                this.computeAzStatus = model.computeAzStatus;
                this.storageAzStatus = model.storageAzStatus;
            } 

            /**
             * <p>The compute disaster recovery status. A value of inuse is returned for the zone where the source cluster resides, and a value of reserved is returned for the zone where the disaster recovery cluster resides. This value is not set for other zones.</p>
             * 
             * <strong>example:</strong>
             * <p>inuse</p>
             */
            public Builder computeAzStatus(String computeAzStatus) {
                this.computeAzStatus = computeAzStatus;
                return this;
            }

            /**
             * <p>The storage disaster recovery status. preparing indicates that preparation is in progress, and ready indicates that the zone is ready.</p>
             * 
             * <strong>example:</strong>
             * <p>ready</p>
             */
            public Builder storageAzStatus(String storageAzStatus) {
                this.storageAzStatus = storageAzStatus;
                return this;
            }

            public Status build() {
                return new Status(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDisasterRecoveryAzResponseBody} extends {@link TeaModel}
     *
     * <p>ListDisasterRecoveryAzResponseBody</p>
     */
    public static class DisasterRecoveriesAvailableZones extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("availableZone")
        private String availableZone;

        @com.aliyun.core.annotation.NameInMap("dataSize")
        private Long dataSize;

        @com.aliyun.core.annotation.NameInMap("id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("projectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("quota")
        private Long quota;

        @com.aliyun.core.annotation.NameInMap("quotaName")
        private String quotaName;

        @com.aliyun.core.annotation.NameInMap("quotaNickname")
        private String quotaNickname;

        @com.aliyun.core.annotation.NameInMap("region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("srcCluster")
        private String srcCluster;

        @com.aliyun.core.annotation.NameInMap("status")
        private Status status;

        @com.aliyun.core.annotation.NameInMap("statusModifiedTime")
        private Long statusModifiedTime;

        @com.aliyun.core.annotation.NameInMap("tableCnt")
        private Long tableCnt;

        private DisasterRecoveriesAvailableZones(Builder builder) {
            this.availableZone = builder.availableZone;
            this.dataSize = builder.dataSize;
            this.id = builder.id;
            this.projectName = builder.projectName;
            this.quota = builder.quota;
            this.quotaName = builder.quotaName;
            this.quotaNickname = builder.quotaNickname;
            this.region = builder.region;
            this.srcCluster = builder.srcCluster;
            this.status = builder.status;
            this.statusModifiedTime = builder.statusModifiedTime;
            this.tableCnt = builder.tableCnt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DisasterRecoveriesAvailableZones create() {
            return builder().build();
        }

        /**
         * @return availableZone
         */
        public String getAvailableZone() {
            return this.availableZone;
        }

        /**
         * @return dataSize
         */
        public Long getDataSize() {
            return this.dataSize;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        /**
         * @return quota
         */
        public Long getQuota() {
            return this.quota;
        }

        /**
         * @return quotaName
         */
        public String getQuotaName() {
            return this.quotaName;
        }

        /**
         * @return quotaNickname
         */
        public String getQuotaNickname() {
            return this.quotaNickname;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return srcCluster
         */
        public String getSrcCluster() {
            return this.srcCluster;
        }

        /**
         * @return status
         */
        public Status getStatus() {
            return this.status;
        }

        /**
         * @return statusModifiedTime
         */
        public Long getStatusModifiedTime() {
            return this.statusModifiedTime;
        }

        /**
         * @return tableCnt
         */
        public Long getTableCnt() {
            return this.tableCnt;
        }

        public static final class Builder {
            private String availableZone; 
            private Long dataSize; 
            private Long id; 
            private String projectName; 
            private Long quota; 
            private String quotaName; 
            private String quotaNickname; 
            private String region; 
            private String srcCluster; 
            private Status status; 
            private Long statusModifiedTime; 
            private Long tableCnt; 

            private Builder() {
            } 

            private Builder(DisasterRecoveriesAvailableZones model) {
                this.availableZone = model.availableZone;
                this.dataSize = model.dataSize;
                this.id = model.id;
                this.projectName = model.projectName;
                this.quota = model.quota;
                this.quotaName = model.quotaName;
                this.quotaNickname = model.quotaNickname;
                this.region = model.region;
                this.srcCluster = model.srcCluster;
                this.status = model.status;
                this.statusModifiedTime = model.statusModifiedTime;
                this.tableCnt = model.tableCnt;
            } 

            /**
             * <p>The ID of the zone corresponding to this entry.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-h</p>
             */
            public Builder availableZone(String availableZone) {
                this.availableZone = availableZone;
                return this;
            }

            /**
             * <p>The amount of data stored in the project. Entries for different zones of the same project return the same project statistics.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder dataSize(Long dataSize) {
                this.dataSize = dataSize;
                return this;
            }

            /**
             * <p>This field is not returned by the current API operation.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name of the project.</p>
             * 
             * <strong>example:</strong>
             * <p>demo_project</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>The minimum number of compute units (CUs) for this compute quota.</p>
             * 
             * <strong>example:</strong>
             * <p>16</p>
             */
            public Builder quota(Long quota) {
                this.quota = quota;
                return this;
            }

            /**
             * <p>The name of the parent quota to which the default compute quota of the project belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>demo_parent_quota</p>
             */
            public Builder quotaName(String quotaName) {
                this.quotaName = quotaName;
                return this;
            }

            /**
             * <p>The alias of the default compute quota for the project.</p>
             * 
             * <strong>example:</strong>
             * <p>demo_quota</p>
             */
            public Builder quotaNickname(String quotaNickname) {
                this.quotaNickname = quotaNickname;
                return this;
            }

            /**
             * <p>The region. This field is not returned by the current API operation.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The name of the source compute cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>demo_cluster</p>
             */
            public Builder srcCluster(String srcCluster) {
                this.srcCluster = srcCluster;
                return this;
            }

            /**
             * <p>The status of the disaster recovery zone.</p>
             */
            public Builder status(Status status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The time when the server generated the status entry for this zone. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1735689600000</p>
             */
            public Builder statusModifiedTime(Long statusModifiedTime) {
                this.statusModifiedTime = statusModifiedTime;
                return this;
            }

            /**
             * <p>The number of project tables recorded in the disaster recovery metadata. Entries for different zones of the same project return the same project statistics.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder tableCnt(Long tableCnt) {
                this.tableCnt = tableCnt;
                return this;
            }

            public DisasterRecoveriesAvailableZones build() {
                return new DisasterRecoveriesAvailableZones(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDisasterRecoveryAzResponseBody} extends {@link TeaModel}
     *
     * <p>ListDisasterRecoveryAzResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("disasterRecoveriesAvailableZones")
        private java.util.List<DisasterRecoveriesAvailableZones> disasterRecoveriesAvailableZones;

        private Data(Builder builder) {
            this.disasterRecoveriesAvailableZones = builder.disasterRecoveriesAvailableZones;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return disasterRecoveriesAvailableZones
         */
        public java.util.List<DisasterRecoveriesAvailableZones> getDisasterRecoveriesAvailableZones() {
            return this.disasterRecoveriesAvailableZones;
        }

        public static final class Builder {
            private java.util.List<DisasterRecoveriesAvailableZones> disasterRecoveriesAvailableZones; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.disasterRecoveriesAvailableZones = model.disasterRecoveriesAvailableZones;
            } 

            /**
             * <p>The list of zone-disaster recovery zones configured for the project. Each element corresponds to a zone. This field is omitted in the response if the project has no disaster recovery registration records or if no compute disaster recovery quota is matched.</p>
             */
            public Builder disasterRecoveriesAvailableZones(java.util.List<DisasterRecoveriesAvailableZones> disasterRecoveriesAvailableZones) {
                this.disasterRecoveriesAvailableZones = disasterRecoveriesAvailableZones;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
