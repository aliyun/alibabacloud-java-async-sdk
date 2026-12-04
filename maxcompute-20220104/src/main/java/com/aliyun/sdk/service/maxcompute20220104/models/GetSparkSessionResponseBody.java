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
 * {@link GetSparkSessionResponseBody} extends {@link TeaModel}
 *
 * <p>GetSparkSessionResponseBody</p>
 */
public class GetSparkSessionResponseBody extends TeaModel {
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

    private GetSparkSessionResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSparkSessionResponseBody create() {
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

        private Builder(GetSparkSessionResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The creation ticket and the retrieved Livy server and Spark session information.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code returned if the API request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>Bad Request</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned if the API request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>Invalid request parameter.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code of the API request.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The unique identifier of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>688003E1-D1B4-5468-957E-2FFB3AC8D79B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetSparkSessionResponseBody build() {
            return new GetSparkSessionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetSparkSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSparkSessionResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cluster")
        private String cluster;

        @com.aliyun.core.annotation.NameInMap("errorMsg")
        private String errorMsg;

        @com.aliyun.core.annotation.NameInMap("gmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("gmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("livyAccessToken")
        private String livyAccessToken;

        @com.aliyun.core.annotation.NameInMap("livyConfig")
        private String livyConfig;

        @com.aliyun.core.annotation.NameInMap("livyInstId")
        private String livyInstId;

        @com.aliyun.core.annotation.NameInMap("livyName")
        private String livyName;

        @com.aliyun.core.annotation.NameInMap("livyQuotaNickName")
        private String livyQuotaNickName;

        @com.aliyun.core.annotation.NameInMap("livyStatus")
        private String livyStatus;

        @com.aliyun.core.annotation.NameInMap("projectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("sparkConfig")
        private String sparkConfig;

        @com.aliyun.core.annotation.NameInMap("sparkId")
        private String sparkId;

        @com.aliyun.core.annotation.NameInMap("sparkKind")
        private String sparkKind;

        @com.aliyun.core.annotation.NameInMap("sparkState")
        private String sparkState;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("tenantId")
        private String tenantId;

        @com.aliyun.core.annotation.NameInMap("ticketId")
        private String ticketId;

        @com.aliyun.core.annotation.NameInMap("userId")
        private String userId;

        @com.aliyun.core.annotation.NameInMap("userType")
        private String userType;

        private Data(Builder builder) {
            this.cluster = builder.cluster;
            this.errorMsg = builder.errorMsg;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.livyAccessToken = builder.livyAccessToken;
            this.livyConfig = builder.livyConfig;
            this.livyInstId = builder.livyInstId;
            this.livyName = builder.livyName;
            this.livyQuotaNickName = builder.livyQuotaNickName;
            this.livyStatus = builder.livyStatus;
            this.projectName = builder.projectName;
            this.sparkConfig = builder.sparkConfig;
            this.sparkId = builder.sparkId;
            this.sparkKind = builder.sparkKind;
            this.sparkState = builder.sparkState;
            this.status = builder.status;
            this.tenantId = builder.tenantId;
            this.ticketId = builder.ticketId;
            this.userId = builder.userId;
            this.userType = builder.userType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return cluster
         */
        public String getCluster() {
            return this.cluster;
        }

        /**
         * @return errorMsg
         */
        public String getErrorMsg() {
            return this.errorMsg;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return livyAccessToken
         */
        public String getLivyAccessToken() {
            return this.livyAccessToken;
        }

        /**
         * @return livyConfig
         */
        public String getLivyConfig() {
            return this.livyConfig;
        }

        /**
         * @return livyInstId
         */
        public String getLivyInstId() {
            return this.livyInstId;
        }

        /**
         * @return livyName
         */
        public String getLivyName() {
            return this.livyName;
        }

        /**
         * @return livyQuotaNickName
         */
        public String getLivyQuotaNickName() {
            return this.livyQuotaNickName;
        }

        /**
         * @return livyStatus
         */
        public String getLivyStatus() {
            return this.livyStatus;
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        /**
         * @return sparkConfig
         */
        public String getSparkConfig() {
            return this.sparkConfig;
        }

        /**
         * @return sparkId
         */
        public String getSparkId() {
            return this.sparkId;
        }

        /**
         * @return sparkKind
         */
        public String getSparkKind() {
            return this.sparkKind;
        }

        /**
         * @return sparkState
         */
        public String getSparkState() {
            return this.sparkState;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return tenantId
         */
        public String getTenantId() {
            return this.tenantId;
        }

        /**
         * @return ticketId
         */
        public String getTicketId() {
            return this.ticketId;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        /**
         * @return userType
         */
        public String getUserType() {
            return this.userType;
        }

        public static final class Builder {
            private String cluster; 
            private String errorMsg; 
            private String gmtCreate; 
            private String gmtModified; 
            private String livyAccessToken; 
            private String livyConfig; 
            private String livyInstId; 
            private String livyName; 
            private String livyQuotaNickName; 
            private String livyStatus; 
            private String projectName; 
            private String sparkConfig; 
            private String sparkId; 
            private String sparkKind; 
            private String sparkState; 
            private String status; 
            private String tenantId; 
            private String ticketId; 
            private String userId; 
            private String userType; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.cluster = model.cluster;
                this.errorMsg = model.errorMsg;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.livyAccessToken = model.livyAccessToken;
                this.livyConfig = model.livyConfig;
                this.livyInstId = model.livyInstId;
                this.livyName = model.livyName;
                this.livyQuotaNickName = model.livyQuotaNickName;
                this.livyStatus = model.livyStatus;
                this.projectName = model.projectName;
                this.sparkConfig = model.sparkConfig;
                this.sparkId = model.sparkId;
                this.sparkKind = model.sparkKind;
                this.sparkState = model.sparkState;
                this.status = model.status;
                this.tenantId = model.tenantId;
                this.ticketId = model.ticketId;
                this.userId = model.userId;
                this.userType = model.userType;
            } 

            /**
             * <p>The identifier of the computing cluster that runs the Livy server. This field may be empty if the instance has not been started.</p>
             * 
             * <strong>example:</strong>
             * <p>AT-120N</p>
             */
            public Builder cluster(String cluster) {
                this.cluster = cluster;
                return this;
            }

            /**
             * <p>The reason recorded when the creation fails.</p>
             * 
             * <strong>example:</strong>
             * <p>Livy server startup failed.</p>
             */
            public Builder errorMsg(String errorMsg) {
                this.errorMsg = errorMsg;
                return this;
            }

            /**
             * <p>The time when the ticket was created.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-26T03:08:56Z</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The time when the ticket was last updated.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-26T03:10:27Z</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The JSON Web Token (JWT) used to access the Livy server. This field may be empty if the server has not generated a token. The example shows a fictitious token.</p>
             * 
             * <strong>example:</strong>
             * <p>eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJleGFtcGxlIn0.example-signature</p>
             */
            public Builder livyAccessToken(String livyAccessToken) {
                this.livyAccessToken = livyAccessToken;
                return this;
            }

            /**
             * <p>The Livy server configuration. The value is a JSON object string in which both the key and value of each item are strings.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;livy.server.spark.total.capacity&quot;:&quot;50&quot;}</p>
             */
            public Builder livyConfig(String livyConfig) {
                this.livyConfig = livyConfig;
                return this;
            }

            /**
             * <p>The ID of the MaxCompute instance that runs the Livy server. This field may be empty if the instance has not been started.</p>
             * 
             * <strong>example:</strong>
             * <p>20261126030000000g001abcde</p>
             */
            public Builder livyInstId(String livyInstId) {
                this.livyInstId = livyInstId;
                return this;
            }

            /**
             * <p>The name of the associated Livy server.</p>
             * 
             * <strong>example:</strong>
             * <p>livy-demo</p>
             */
            public Builder livyName(String livyName) {
                this.livyName = livyName;
                return this;
            }

            /**
             * <p>The name of the MaxCompute computing quota used by the Livy server.</p>
             * 
             * <strong>example:</strong>
             * <p>spark_demo_quota</p>
             */
            public Builder livyQuotaNickName(String livyQuotaNickName) {
                this.livyQuotaNickName = livyQuotaNickName;
                return this;
            }

            /**
             * <p>The status of the associated Livy server. Valid values:</p>
             * <ul>
             * <li>Waiting: Waiting to start.</li>
             * <li>Starting: Starting.</li>
             * <li>Running: Running.</li>
             * <li>Restarting: Restarting.</li>
             * <li>Terminating: Terminating.</li>
             * <li>Terminated: Terminated.</li>
             * <li>Failed: Failed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder livyStatus(String livyStatus) {
                this.livyStatus = livyStatus;
                return this;
            }

            /**
             * <p>The name of the MaxCompute project to which the Livy server belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>spark_demo_project</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>The Spark session configuration retrieved from Livy, returned as a JSON object string.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;spark.executor.instances&quot;:&quot;2&quot;}</p>
             */
            public Builder sparkConfig(String sparkConfig) {
                this.sparkConfig = sparkConfig;
                return this;
            }

            /**
             * <p>The identifier of the Spark session in the associated Livy server. This field may be empty if the session has not been created.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder sparkId(String sparkId) {
                this.sparkId = sparkId;
                return this;
            }

            /**
             * <p>The type of the Spark session retrieved from Livy.</p>
             * 
             * <strong>example:</strong>
             * <p>pyspark</p>
             */
            public Builder sparkKind(String sparkKind) {
                this.sparkKind = sparkKind;
                return this;
            }

            /**
             * <p>The running status of the Spark session retrieved from Livy. A value of idle indicates that the session is ready and idle.</p>
             * 
             * <strong>example:</strong>
             * <p>idle</p>
             */
            public Builder sparkState(String sparkState) {
                this.sparkState = sparkState;
                return this;
            }

            /**
             * <p>The asynchronous creation status. Valid values:</p>
             * <ul>
             * <li>pending: The creation is in progress.</li>
             * <li>created: The creation is complete.</li>
             * <li>failed: The creation failed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>created</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The ID of the MaxCompute tenant that submitted the creation request.</p>
             * 
             * <strong>example:</strong>
             * <p>2000000000000000</p>
             */
            public Builder tenantId(String tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The ticket ID of the creation request.</p>
             * 
             * <strong>example:</strong>
             * <p>3f82546c-fc23-49cb-97b9-001d69cc5218</p>
             */
            public Builder ticketId(String ticketId) {
                this.ticketId = ticketId;
                return this;
            }

            /**
             * <p>The ID of the user that submitted the creation request.</p>
             * 
             * <strong>example:</strong>
             * <p>1000000000000000</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>The account type of the user to which the Livy server belongs. Valid values:</p>
             * <ul>
             * <li>customer: Alibaba Cloud account.</li>
             * <li>sub: RAM user.</li>
             * <li>AssumedRoleUser: STS temporary identity.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>customer</p>
             */
            public Builder userType(String userType) {
                this.userType = userType;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
