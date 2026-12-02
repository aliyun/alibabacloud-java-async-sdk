// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starrocks20221019.models;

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
 * {@link GetNodeGroupFeatureGateResponseBody} extends {@link TeaModel}
 *
 * <p>GetNodeGroupFeatureGateResponseBody</p>
 */
public class GetNodeGroupFeatureGateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("ErrCode")
    private String errCode;

    @com.aliyun.core.annotation.NameInMap("ErrMessage")
    private String errMessage;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("Total")
    private Integer total;

    private GetNodeGroupFeatureGateResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.data = builder.data;
        this.errCode = builder.errCode;
        this.errMessage = builder.errMessage;
        this.httpStatusCode = builder.httpStatusCode;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetNodeGroupFeatureGateResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessDeniedDetail
     */
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return errCode
     */
    public String getErrCode() {
        return this.errCode;
    }

    /**
     * @return errMessage
     */
    public String getErrMessage() {
        return this.errMessage;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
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

    /**
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    public static final class Builder {
        private String accessDeniedDetail; 
        private Data data; 
        private String errCode; 
        private String errMessage; 
        private Integer httpStatusCode; 
        private String requestId; 
        private Boolean success; 
        private Integer total; 

        private Builder() {
        } 

        private Builder(GetNodeGroupFeatureGateResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.data = model.data;
            this.errCode = model.errCode;
            this.errMessage = model.errMessage;
            this.httpStatusCode = model.httpStatusCode;
            this.requestId = model.requestId;
            this.success = model.success;
            this.total = model.total;
        } 

        /**
         * <p>AccessDeniedDetail</p>
         * 
         * <strong>example:</strong>
         * <p>{     &quot;PolicyType&quot;: &quot;AccountLevelIdentityBasedPolicy&quot;,     &quot;AuthPrincipalOwnerId&quot;: &quot;xxx&quot;,     &quot;EncodedDiagnosticMessage&quot;: &quot;xxx&quot;,     &quot;AuthPrincipalType&quot;: &quot;xxx&quot;,     &quot;AuthPrincipalDisplayName&quot;: &quot;xxx&quot;,     &quot;NoPermissionType&quot;: &quot;ImplicitDeny&quot;,     &quot;AuthAction&quot;: &quot;sr:xxx&quot;   }</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The returned data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidParams</p>
         */
        public Builder errCode(String errCode) {
            this.errCode = errCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>Invalid params: [instance not exists].</p>
         */
        public Builder errMessage(String errMessage) {
            this.errMessage = errMessage;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>32A44F0D-BFF6-5664-999A-218BBDE7****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of instances.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        public GetNodeGroupFeatureGateResponseBody build() {
            return new GetNodeGroupFeatureGateResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetNodeGroupFeatureGateResponseBody} extends {@link TeaModel}
     *
     * <p>GetNodeGroupFeatureGateResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("NeedRestartAfterModifyDiskSize")
        private Boolean needRestartAfterModifyDiskSize;

        @com.aliyun.core.annotation.NameInMap("SupportFastModeModifyResource")
        private Boolean supportFastModeModifyResource;

        @com.aliyun.core.annotation.NameInMap("SupportFastRestart")
        private Boolean supportFastRestart;

        @com.aliyun.core.annotation.NameInMap("SupportModifySpecType")
        private Boolean supportModifySpecType;

        private Data(Builder builder) {
            this.needRestartAfterModifyDiskSize = builder.needRestartAfterModifyDiskSize;
            this.supportFastModeModifyResource = builder.supportFastModeModifyResource;
            this.supportFastRestart = builder.supportFastRestart;
            this.supportModifySpecType = builder.supportModifySpecType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return needRestartAfterModifyDiskSize
         */
        public Boolean getNeedRestartAfterModifyDiskSize() {
            return this.needRestartAfterModifyDiskSize;
        }

        /**
         * @return supportFastModeModifyResource
         */
        public Boolean getSupportFastModeModifyResource() {
            return this.supportFastModeModifyResource;
        }

        /**
         * @return supportFastRestart
         */
        public Boolean getSupportFastRestart() {
            return this.supportFastRestart;
        }

        /**
         * @return supportModifySpecType
         */
        public Boolean getSupportModifySpecType() {
            return this.supportModifySpecType;
        }

        public static final class Builder {
            private Boolean needRestartAfterModifyDiskSize; 
            private Boolean supportFastModeModifyResource; 
            private Boolean supportFastRestart; 
            private Boolean supportModifySpecType; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.needRestartAfterModifyDiskSize = model.needRestartAfterModifyDiskSize;
                this.supportFastModeModifyResource = model.supportFastModeModifyResource;
                this.supportFastRestart = model.supportFastRestart;
                this.supportModifySpecType = model.supportModifySpecType;
            } 

            /**
             * <p>Indicates whether nodes must be restarted after the disk size is modified.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder needRestartAfterModifyDiskSize(Boolean needRestartAfterModifyDiskSize) {
                this.needRestartAfterModifyDiskSize = needRestartAfterModifyDiskSize;
                return this;
            }

            /**
             * <p>Indicates whether resources can be modified by using fast restart.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportFastModeModifyResource(Boolean supportFastModeModifyResource) {
                this.supportFastModeModifyResource = supportFastModeModifyResource;
                return this;
            }

            /**
             * <p>Indicates whether fast restart is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportFastRestart(Boolean supportFastRestart) {
                this.supportFastRestart = supportFastRestart;
                return this;
            }

            /**
             * <p>Indicates whether the specification type can be modified.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportModifySpecType(Boolean supportModifySpecType) {
                this.supportModifySpecType = supportModifySpecType;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
