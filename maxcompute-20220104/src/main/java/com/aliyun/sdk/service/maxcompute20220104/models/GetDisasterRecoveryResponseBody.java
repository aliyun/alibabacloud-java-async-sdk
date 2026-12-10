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
 * {@link GetDisasterRecoveryResponseBody} extends {@link TeaModel}
 *
 * <p>GetDisasterRecoveryResponseBody</p>
 */
public class GetDisasterRecoveryResponseBody extends TeaModel {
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

    private GetDisasterRecoveryResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDisasterRecoveryResponseBody create() {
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

        private Builder(GetDisasterRecoveryResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The disaster recovery details of the specified project. This parameter is empty if no disaster recovery registration record exists.</p>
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

        public GetDisasterRecoveryResponseBody build() {
            return new GetDisasterRecoveryResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetDisasterRecoveryResponseBody} extends {@link TeaModel}
     *
     * <p>GetDisasterRecoveryResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("azStatusDetail")
        private java.util.Map<String, DataAzStatusDetailValue> azStatusDetail;

        @com.aliyun.core.annotation.NameInMap("createTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("dataSize")
        private Long dataSize;

        @com.aliyun.core.annotation.NameInMap("drCreateTime")
        private Long drCreateTime;

        @com.aliyun.core.annotation.NameInMap("drStatus")
        private String drStatus;

        @com.aliyun.core.annotation.NameInMap("id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("isComputeDr")
        private Boolean isComputeDr;

        @com.aliyun.core.annotation.NameInMap("isResourceDr")
        private Boolean isResourceDr;

        @com.aliyun.core.annotation.NameInMap("lastSwitchTime")
        private Long lastSwitchTime;

        @com.aliyun.core.annotation.NameInMap("projectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("quotaNickname")
        private String quotaNickname;

        @com.aliyun.core.annotation.NameInMap("region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("tableCnt")
        private Long tableCnt;

        private Data(Builder builder) {
            this.azStatusDetail = builder.azStatusDetail;
            this.createTime = builder.createTime;
            this.dataSize = builder.dataSize;
            this.drCreateTime = builder.drCreateTime;
            this.drStatus = builder.drStatus;
            this.id = builder.id;
            this.isComputeDr = builder.isComputeDr;
            this.isResourceDr = builder.isResourceDr;
            this.lastSwitchTime = builder.lastSwitchTime;
            this.projectName = builder.projectName;
            this.quotaNickname = builder.quotaNickname;
            this.region = builder.region;
            this.status = builder.status;
            this.tableCnt = builder.tableCnt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return azStatusDetail
         */
        public java.util.Map<String, DataAzStatusDetailValue> getAzStatusDetail() {
            return this.azStatusDetail;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return dataSize
         */
        public Long getDataSize() {
            return this.dataSize;
        }

        /**
         * @return drCreateTime
         */
        public Long getDrCreateTime() {
            return this.drCreateTime;
        }

        /**
         * @return drStatus
         */
        public String getDrStatus() {
            return this.drStatus;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return isComputeDr
         */
        public Boolean getIsComputeDr() {
            return this.isComputeDr;
        }

        /**
         * @return isResourceDr
         */
        public Boolean getIsResourceDr() {
            return this.isResourceDr;
        }

        /**
         * @return lastSwitchTime
         */
        public Long getLastSwitchTime() {
            return this.lastSwitchTime;
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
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
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return tableCnt
         */
        public Long getTableCnt() {
            return this.tableCnt;
        }

        public static final class Builder {
            private java.util.Map<String, DataAzStatusDetailValue> azStatusDetail; 
            private String createTime; 
            private Long dataSize; 
            private Long drCreateTime; 
            private String drStatus; 
            private Long id; 
            private Boolean isComputeDr; 
            private Boolean isResourceDr; 
            private Long lastSwitchTime; 
            private String projectName; 
            private String quotaNickname; 
            private String region; 
            private String status; 
            private Long tableCnt; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.azStatusDetail = model.azStatusDetail;
                this.createTime = model.createTime;
                this.dataSize = model.dataSize;
                this.drCreateTime = model.drCreateTime;
                this.drStatus = model.drStatus;
                this.id = model.id;
                this.isComputeDr = model.isComputeDr;
                this.isResourceDr = model.isResourceDr;
                this.lastSwitchTime = model.lastSwitchTime;
                this.projectName = model.projectName;
                this.quotaNickname = model.quotaNickname;
                this.region = model.region;
                this.status = model.status;
                this.tableCnt = model.tableCnt;
            } 

            /**
             * <p>The disaster recovery status of each zone. The key is the zone identifier, and the value is the status object of the zone.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;cn-hangzhou-h&quot;:{&quot;storageAzStatus&quot;:&quot;inuse&quot;,&quot;computeAzStatus&quot;:&quot;inuse&quot;}}</p>
             */
            public Builder azStatusDetail(java.util.Map<String, DataAzStatusDetailValue> azStatusDetail) {
                this.azStatusDetail = azStatusDetail;
                return this;
            }

            /**
             * <p>The time when disaster recovery was created. This field is not returned by the current API operation.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-04T08:00:00Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The volume of data stored in the project.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder dataSize(Long dataSize) {
                this.dataSize = dataSize;
                return this;
            }

            /**
             * <p>The creation time of the disaster recovery registration for the project, represented as a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1735689600000</p>
             */
            public Builder drCreateTime(Long drCreateTime) {
                this.drCreateTime = drCreateTime;
                return this;
            }

            /**
             * <p>The storage disaster recovery status of the project. Valid values:</p>
             * <ul>
             * <li>preparing: Disaster recovery is being enabled.</li>
             * <li>inuse: Disaster recovery is enabled.</li>
             * <li>shrinking: Disaster recovery is being disabled.</li>
             * <li>normal: Storage is restored to normal.</li>
             * <li>failed: Status transition failed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>inuse</p>
             */
            public Builder drStatus(String drStatus) {
                this.drStatus = drStatus;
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
             * <p>Indicates whether disaster recovery is enabled for compute.</p>
             */
            public Builder isComputeDr(Boolean isComputeDr) {
                this.isComputeDr = isComputeDr;
                return this;
            }

            /**
             * <p>Indicates whether disaster recovery is enabled for resources.</p>
             */
            public Builder isResourceDr(Boolean isResourceDr) {
                this.isResourceDr = isResourceDr;
                return this;
            }

            /**
             * <p>The time when the default compute quota of the project last switched zones, represented as a UNIX timestamp in milliseconds. This field is empty if no switch time is available.</p>
             * 
             * <strong>example:</strong>
             * <p>1735776000000</p>
             */
            public Builder lastSwitchTime(Long lastSwitchTime) {
                this.lastSwitchTime = lastSwitchTime;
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
             * <p>The quota name. This field is not returned by the current API operation.</p>
             * 
             * <strong>example:</strong>
             * <p>quota-demo</p>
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
             * <p>The running status. This field is not returned by the current API operation.</p>
             * 
             * <strong>example:</strong>
             * <p>inuse</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The number of tables recorded in the disaster recovery metadata.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder tableCnt(Long tableCnt) {
                this.tableCnt = tableCnt;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
