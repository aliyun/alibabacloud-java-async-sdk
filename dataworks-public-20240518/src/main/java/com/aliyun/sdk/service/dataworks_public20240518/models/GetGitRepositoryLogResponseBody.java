// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link GetGitRepositoryLogResponseBody} extends {@link TeaModel}
 *
 * <p>GetGitRepositoryLogResponseBody</p>
 */
public class GetGitRepositoryLogResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("LogContent")
    private String logContent;

    @com.aliyun.core.annotation.NameInMap("NextOffset")
    private Long nextOffset;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalLength")
    private Long totalLength;

    private GetGitRepositoryLogResponseBody(Builder builder) {
        this.logContent = builder.logContent;
        this.nextOffset = builder.nextOffset;
        this.requestId = builder.requestId;
        this.totalLength = builder.totalLength;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetGitRepositoryLogResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return logContent
     */
    public String getLogContent() {
        return this.logContent;
    }

    /**
     * @return nextOffset
     */
    public Long getNextOffset() {
        return this.nextOffset;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalLength
     */
    public Long getTotalLength() {
        return this.totalLength;
    }

    public static final class Builder {
        private String logContent; 
        private Long nextOffset; 
        private String requestId; 
        private Long totalLength; 

        private Builder() {
        } 

        private Builder(GetGitRepositoryLogResponseBody model) {
            this.logContent = model.logContent;
            this.nextOffset = model.nextOffset;
            this.requestId = model.requestId;
            this.totalLength = model.totalLength;
        } 

        /**
         * <p>The log text segment.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder logContent(String logContent) {
            this.logContent = logContent;
            return this;
        }

        /**
         * <p>The byte offset for the next read.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder nextOffset(Long nextOffset) {
            this.nextOffset = nextOffset;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>request-id</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of bytes of the current log.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalLength(Long totalLength) {
            this.totalLength = totalLength;
            return this;
        }

        public GetGitRepositoryLogResponseBody build() {
            return new GetGitRepositoryLogResponseBody(this);
        } 

    } 

}
