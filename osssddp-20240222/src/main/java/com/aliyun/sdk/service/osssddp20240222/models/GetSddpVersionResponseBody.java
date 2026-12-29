// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link GetSddpVersionResponseBody} extends {@link TeaModel}
 *
 * <p>GetSddpVersionResponseBody</p>
 */
public class GetSddpVersionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Content")
    private Integer content;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetSddpVersionResponseBody(Builder builder) {
        this.content = builder.content;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSddpVersionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return content
     */
    public Integer getContent() {
        return this.content;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Integer content; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetSddpVersionResponseBody model) {
            this.content = model.content;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The version number of Sensitive Data Discovery and Protection (SDDP).</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder content(Integer content) {
            this.content = content;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9A5A8001-B192-50DB-A3ED-7BF63D0741C9</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetSddpVersionResponseBody build() {
            return new GetSddpVersionResponseBody(this);
        } 

    } 

}
