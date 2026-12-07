// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link CheckSasePermissionResponseBody} extends {@link TeaModel}
 *
 * <p>CheckSasePermissionResponseBody</p>
 */
public class CheckSasePermissionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Authorize")
    private Boolean authorize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private CheckSasePermissionResponseBody(Builder builder) {
        this.authorize = builder.authorize;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CheckSasePermissionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return authorize
     */
    public Boolean getAuthorize() {
        return this.authorize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Boolean authorize; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CheckSasePermissionResponseBody model) {
            this.authorize = model.authorize;
            this.requestId = model.requestId;
        } 

        /**
         * <p>Indicates whether SASE service authorization has been granted.</p>
         */
        public Builder authorize(Boolean authorize) {
            this.authorize = authorize;
            return this;
        }

        /**
         * <p>The unique ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CheckSasePermissionResponseBody build() {
            return new CheckSasePermissionResponseBody(this);
        } 

    } 

}
