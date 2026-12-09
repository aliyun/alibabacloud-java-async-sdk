// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mse20190531.models;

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
 * {@link RedraftNacosSkillVersionResponseBody} extends {@link TeaModel}
 *
 * <p>RedraftNacosSkillVersionResponseBody</p>
 */
public class RedraftNacosSkillVersionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private RedraftNacosSkillVersionResponseBody(Builder builder) {
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RedraftNacosSkillVersionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String requestId; 

        private Builder() {
        } 

        private Builder(RedraftNacosSkillVersionResponseBody model) {
            this.requestId = model.requestId;
        } 

        /**
         * <p>The unique identifier of the request, which is used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>01A21B08-0DD9-56B1-8946-3A0BB16A113E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public RedraftNacosSkillVersionResponseBody build() {
            return new RedraftNacosSkillVersionResponseBody(this);
        } 

    } 

}
