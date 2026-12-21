// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aideepsign20260511.models;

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
 * {@link ListOssObjectResponseBody} extends {@link TeaModel}
 *
 * <p>ListOssObjectResponseBody</p>
 */
public class ListOssObjectResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("FileCount")
    private Long fileCount;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("LimitExceeded")
    private Boolean limitExceeded;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListOssObjectResponseBody(Builder builder) {
        this.code = builder.code;
        this.fileCount = builder.fileCount;
        this.httpStatusCode = builder.httpStatusCode;
        this.limitExceeded = builder.limitExceeded;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListOssObjectResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return fileCount
     */
    public Long getFileCount() {
        return this.fileCount;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return limitExceeded
     */
    public Boolean getLimitExceeded() {
        return this.limitExceeded;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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
        private String code; 
        private Long fileCount; 
        private Integer httpStatusCode; 
        private Boolean limitExceeded; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListOssObjectResponseBody model) {
            this.code = model.code;
            this.fileCount = model.fileCount;
            this.httpStatusCode = model.httpStatusCode;
            this.limitExceeded = model.limitExceeded;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The return code.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The exact number of files in the directory when LimitExceeded is false. Returns 0 for an empty directory. When LimitExceeded is true, returns the limit plus 1, indicating that there are at least this many files.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        public Builder fileCount(Long fileCount) {
            this.fileCount = fileCount;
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
         * <p>Indicates whether the file count exceeds the limit for C2PA batch signing tasks. The value is false when the count exactly reaches the limit. The service immediately returns true after finding the first file that exceeds the limit.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder limitExceeded(Boolean limitExceeded) {
            this.limitExceeded = limitExceeded;
            return this;
        }

        /**
         * <p>The response message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>01A03DCE-4091-1A91-9810-692C3D783877</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListOssObjectResponseBody build() {
            return new ListOssObjectResponseBody(this);
        } 

    } 

}
