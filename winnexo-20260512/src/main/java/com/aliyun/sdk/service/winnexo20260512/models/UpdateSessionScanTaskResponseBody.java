// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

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
 * {@link UpdateSessionScanTaskResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateSessionScanTaskResponseBody</p>
 */
public class UpdateSessionScanTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("definitionId")
    private String definitionId;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("version")
    private Integer version;

    private UpdateSessionScanTaskResponseBody(Builder builder) {
        this.code = builder.code;
        this.definitionId = builder.definitionId;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSessionScanTaskResponseBody create() {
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
     * @return definitionId
     */
    public String getDefinitionId() {
        return this.definitionId;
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
     * @return version
     */
    public Integer getVersion() {
        return this.version;
    }

    public static final class Builder {
        private String code; 
        private String definitionId; 
        private String message; 
        private String requestId; 
        private Integer version; 

        private Builder() {
        } 

        private Builder(UpdateSessionScanTaskResponseBody model) {
            this.code = model.code;
            this.definitionId = model.definitionId;
            this.message = model.message;
            this.requestId = model.requestId;
            this.version = model.version;
        } 

        /**
         * <p>The business status code. A value of 200 indicates success. A backend error code, such as ERR.* or InvalidParameter.*, indicates failure.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The ID of the task definition, which is returned by the create or list task operation. The value is a positive integer in text format.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        public Builder definitionId(String definitionId) {
            this.definitionId = definitionId;
            return this;
        }

        /**
         * <p>The error description. This parameter is empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request tracking ID.</p>
         * 
         * <strong>example:</strong>
         * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The current version of the task. When updating, pass the version number returned by the most recent query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder version(Integer version) {
            this.version = version;
            return this;
        }

        public UpdateSessionScanTaskResponseBody build() {
            return new UpdateSessionScanTaskResponseBody(this);
        } 

    } 

}
