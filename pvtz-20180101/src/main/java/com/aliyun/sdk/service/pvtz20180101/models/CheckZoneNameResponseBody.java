// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pvtz20180101.models;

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
 * {@link CheckZoneNameResponseBody} extends {@link TeaModel}
 *
 * <p>CheckZoneNameResponseBody</p>
 */
public class CheckZoneNameResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Check")
    private Boolean check;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private CheckZoneNameResponseBody(Builder builder) {
        this.check = builder.check;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CheckZoneNameResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return check
     */
    public Boolean getCheck() {
        return this.check;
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
        private Boolean check; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(CheckZoneNameResponseBody model) {
            this.check = model.check;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The check result. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The zone can be added.</li>
         * <li><strong>false</strong>: The zone cannot be added.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder check(Boolean check) {
            this.check = check;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>CA29B88F-A571-4123-80D5-768AC2F7F806</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public CheckZoneNameResponseBody build() {
            return new CheckZoneNameResponseBody(this);
        } 

    } 

}
