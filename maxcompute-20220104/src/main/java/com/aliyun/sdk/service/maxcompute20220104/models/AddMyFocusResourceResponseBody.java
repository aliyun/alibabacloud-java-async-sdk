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
 * {@link AddMyFocusResourceResponseBody} extends {@link TeaModel}
 *
 * <p>AddMyFocusResourceResponseBody</p>
 */
public class AddMyFocusResourceResponseBody extends TeaModel {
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

    private AddMyFocusResourceResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddMyFocusResourceResponseBody create() {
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

        private Builder(AddMyFocusResourceResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The focused resource that is successfully added. The response returns the resource type, name, and extended information from the request.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code returned when the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>ILLEGAL_ARGUMENT</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned when the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>resType cannot be empty</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code corresponding to the error response. The example shows the status code for a request parameter validation failure.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The request ID of the current call. You can use this ID to query request logs and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public AddMyFocusResourceResponseBody build() {
            return new AddMyFocusResourceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link AddMyFocusResourceResponseBody} extends {@link TeaModel}
     *
     * <p>AddMyFocusResourceResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("resExt")
        private String resExt;

        @com.aliyun.core.annotation.NameInMap("resName")
        private String resName;

        @com.aliyun.core.annotation.NameInMap("resType")
        private String resType;

        private Data(Builder builder) {
            this.resExt = builder.resExt;
            this.resName = builder.resName;
            this.resType = builder.resType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return resExt
         */
        public String getResExt() {
            return this.resExt;
        }

        /**
         * @return resName
         */
        public String getResName() {
            return this.resName;
        }

        /**
         * @return resType
         */
        public String getResType() {
            return this.resType;
        }

        public static final class Builder {
            private String resExt; 
            private String resName; 
            private String resType; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.resExt = model.resExt;
                this.resName = model.resName;
                this.resType = model.resType;
            } 

            /**
             * <p>The optional extended information saved with the focus entry. The console saves the region where the resource is located as a JSON string.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;regionId&quot;:&quot;cn-hangzhou&quot;}</p>
             */
            public Builder resExt(String resExt) {
                this.resExt = resExt;
                return this;
            }

            /**
             * <p>The name of the resource to focus on. Use the project name for projects and the quota name for quotas.</p>
             * 
             * <strong>example:</strong>
             * <p>example_project</p>
             */
            public Builder resName(String resName) {
                this.resName = resName;
                return this;
            }

            /**
             * <p>The type of the resource to focus on. Use PROJECT for projects.</p>
             * 
             * <strong>example:</strong>
             * <p>PROJECT</p>
             */
            public Builder resType(String resType) {
                this.resType = resType;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
