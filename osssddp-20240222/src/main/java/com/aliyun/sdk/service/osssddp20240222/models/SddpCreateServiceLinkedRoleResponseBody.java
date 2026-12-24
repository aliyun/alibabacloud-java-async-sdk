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
 * {@link SddpCreateServiceLinkedRoleResponseBody} extends {@link TeaModel}
 *
 * <p>SddpCreateServiceLinkedRoleResponseBody</p>
 */
public class SddpCreateServiceLinkedRoleResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("HasPermission")
    private Boolean hasPermission;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private SddpCreateServiceLinkedRoleResponseBody(Builder builder) {
        this.hasPermission = builder.hasPermission;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpCreateServiceLinkedRoleResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return hasPermission
     */
    public Boolean getHasPermission() {
        return this.hasPermission;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Boolean hasPermission; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(SddpCreateServiceLinkedRoleResponseBody model) {
            this.hasPermission = model.hasPermission;
            this.requestId = model.requestId;
        } 

        /**
         * <p>Indicates whether the service-linked role is successfully activated. Valid values:</p>
         * <ul>
         * <li>true: Activated.</li>
         * <li>false: Not activated.</li>
         * </ul>
         */
        public Builder hasPermission(Boolean hasPermission) {
            this.hasPermission = hasPermission;
            return this;
        }

        /**
         * <p>The unique ID of the request. You can use the ID to query call records.</p>
         * 
         * <strong>example:</strong>
         * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SddpCreateServiceLinkedRoleResponseBody build() {
            return new SddpCreateServiceLinkedRoleResponseBody(this);
        } 

    } 

}
