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
 * {@link ListMyFocusResourceResponseBody} extends {@link TeaModel}
 *
 * <p>ListMyFocusResourceResponseBody</p>
 */
public class ListMyFocusResourceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListMyFocusResourceResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListMyFocusResourceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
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
        private java.util.List<Data> data; 
        private String errorCode; 
        private String errorMsg; 
        private Integer httpCode; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListMyFocusResourceResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of resources that match the filter conditions. If no resources match the conditions, an empty list is returned.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code returned when the call fails. The example indicates an internal server error.</p>
         * 
         * <strong>example:</strong>
         * <p>INTERNAL_SERVER_ERROR</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned when the call fails. The example indicates a database operation failure.</p>
         * 
         * <strong>example:</strong>
         * <p>Database operation failed</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code of the error response. The example indicates that the server encountered an unexpected exception.</p>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The request ID of the current call, which can be used to query request logs and troubleshoot exceptions.</p>
         * 
         * <strong>example:</strong>
         * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListMyFocusResourceResponseBody build() {
            return new ListMyFocusResourceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListMyFocusResourceResponseBody} extends {@link TeaModel}
     *
     * <p>ListMyFocusResourceResponseBody</p>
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
             * <p>The extended information saved in the watchlist entry. The console saves the region of the resource as a JSON string.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;regionId&quot;:&quot;cn-hangzhou&quot;}</p>
             */
            public Builder resExt(String resExt) {
                this.resExt = resExt;
                return this;
            }

            /**
             * <p>The project name or quota name of the watchlist entry.</p>
             * 
             * <strong>example:</strong>
             * <p>example_project</p>
             */
            public Builder resName(String resName) {
                this.resName = resName;
                return this;
            }

            /**
             * <p>The resource type of the watchlist entry. The value is PROJECT for projects.</p>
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
