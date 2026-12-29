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
 * {@link SddpCheckServiceLinkedRoleResponseBody} extends {@link TeaModel}
 *
 * <p>SddpCheckServiceLinkedRoleResponseBody</p>
 */
public class SddpCheckServiceLinkedRoleResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Exists")
    private Boolean exists;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private SddpCheckServiceLinkedRoleResponseBody(Builder builder) {
        this.exists = builder.exists;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpCheckServiceLinkedRoleResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return exists
     */
    public Boolean getExists() {
        return this.exists;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Boolean exists; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(SddpCheckServiceLinkedRoleResponseBody model) {
            this.exists = model.exists;
            this.requestId = model.requestId;
        } 

        /**
         * <p>Indicates whether the service-linked role exists. Valid values:</p>
         * <ul>
         * <li>true: The role exists.</li>
         * <li>false: The role does not exist.</li>
         * </ul>
         */
        public Builder exists(Boolean exists) {
            this.exists = exists;
            return this;
        }

        /**
         * <p>The unique identifier of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SddpCheckServiceLinkedRoleResponseBody build() {
            return new SddpCheckServiceLinkedRoleResponseBody(this);
        } 

    } 

}
