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
 * {@link CreateLivyServerResponseBody} extends {@link TeaModel}
 *
 * <p>CreateLivyServerResponseBody</p>
 */
public class CreateLivyServerResponseBody extends TeaModel {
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

    private CreateLivyServerResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateLivyServerResponseBody create() {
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

        private Builder(CreateLivyServerResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The information about the Livy server submitted for creation.</p>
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

        public CreateLivyServerResponseBody build() {
            return new CreateLivyServerResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateLivyServerResponseBody} extends {@link TeaModel}
     *
     * <p>CreateLivyServerResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("accessToken")
        private String accessToken;

        @com.aliyun.core.annotation.NameInMap("cluster")
        private String cluster;

        @com.aliyun.core.annotation.NameInMap("config")
        private String config;

        @com.aliyun.core.annotation.NameInMap("errorMsg")
        private String errorMsg;

        @com.aliyun.core.annotation.NameInMap("gmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("gmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("instId")
        private String instId;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("projectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("quota")
        private String quota;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("tenantId")
        private String tenantId;

        @com.aliyun.core.annotation.NameInMap("userId")
        private String userId;

        @com.aliyun.core.annotation.NameInMap("userType")
        private String userType;

        private Data(Builder builder) {
            this.accessToken = builder.accessToken;
            this.cluster = builder.cluster;
            this.config = builder.config;
            this.errorMsg = builder.errorMsg;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.instId = builder.instId;
            this.name = builder.name;
            this.projectName = builder.projectName;
            this.quota = builder.quota;
            this.status = builder.status;
            this.tenantId = builder.tenantId;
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
         * @return accessToken
         */
        public String getAccessToken() {
            return this.accessToken;
        }

        /**
         * @return cluster
         */
        public String getCluster() {
            return this.cluster;
        }

        /**
         * @return config
         */
        public String getConfig() {
            return this.config;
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
         * @return instId
         */
        public String getInstId() {
            return this.instId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
        public String getQuota() {
            return this.quota;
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
            private String accessToken; 
            private String cluster; 
            private String config; 
            private String errorMsg; 
            private String gmtCreate; 
            private String gmtModified; 
            private String instId; 
            private String name; 
            private String projectName; 
            private String quota; 
            private String status; 
            private String tenantId; 
            private String userId; 
            private String userType; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.accessToken = model.accessToken;
                this.cluster = model.cluster;
                this.config = model.config;
                this.errorMsg = model.errorMsg;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.instId = model.instId;
                this.name = model.name;
                this.projectName = model.projectName;
                this.quota = model.quota;
                this.status = model.status;
                this.tenantId = model.tenantId;
                this.userId = model.userId;
                this.userType = model.userType;
            } 

            /**
             * <p>The JSON Web Token (JWT) used to access the Livy server. This field may be empty if the server has not generated a token. The example is a fictitious token.</p>
             * 
             * <strong>example:</strong>
             * <p>eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJleGFtcGxlIn0.example-signature</p>
             */
            public Builder accessToken(String accessToken) {
                this.accessToken = accessToken;
                return this;
            }

            /**
             * <p>The identifier of the compute cluster on which the Livy server runs. This field may be empty if the instance has not started.</p>
             * 
             * <strong>example:</strong>
             * <p>AT-120N</p>
             */
            public Builder cluster(String cluster) {
                this.cluster = cluster;
                return this;
            }

            /**
             * <p>The configuration of the Livy server. The value is a JSON object string where both the key and value of each item are strings.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;livy.server.spark.total.capacity&quot;:&quot;50&quot;}</p>
             */
            public Builder config(String config) {
                this.config = config;
                return this;
            }

            /**
             * <p>The reason recorded when the Livy server fails to run.</p>
             * 
             * <strong>example:</strong>
             * <p>Livy server startup failed.</p>
             */
            public Builder errorMsg(String errorMsg) {
                this.errorMsg = errorMsg;
                return this;
            }

            /**
             * <p>The time when the Livy server was created.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-26T03:08:56Z</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The time when the Livy server was last updated.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-26T03:10:27Z</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The ID of the MaxCompute instance on which the Livy server runs. This field may be empty if the instance has not started.</p>
             * 
             * <strong>example:</strong>
             * <p>20261126030000000g001abcde</p>
             */
            public Builder instId(String instId) {
                this.instId = instId;
                return this;
            }

            /**
             * <p>The name of the Livy server. The name is unique within the same user.</p>
             * 
             * <strong>example:</strong>
             * <p>livy-demo</p>
             */
            public Builder name(String name) {
                this.name = name;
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
             * <p>The name of the compute quota defined in the legacy version. The create operation may not return this field. You can call GetLivyServer to query quotaNickName.</p>
             * 
             * <strong>example:</strong>
             * <p>spark_demo_quota</p>
             */
            public Builder quota(String quota) {
                this.quota = quota;
                return this;
            }

            /**
             * <p>When the creation request is returned, the status is Waiting, which indicates that the server is waiting to start. Call GetLivyServer to query the subsequent status.</p>
             * 
             * <strong>example:</strong>
             * <p>Waiting</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The ID of the MaxCompute tenant to which the Livy server belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>2000000000000000</p>
             */
            public Builder tenantId(String tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The ID of the user to which the Livy server belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>1000000000000000</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>The account type of the user to which the Livy server belongs. A value of customer indicates an Alibaba Cloud account, sub indicates a RAM user, and AssumedRoleUser indicates a Security Token Service (STS) temporary identity.</p>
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
