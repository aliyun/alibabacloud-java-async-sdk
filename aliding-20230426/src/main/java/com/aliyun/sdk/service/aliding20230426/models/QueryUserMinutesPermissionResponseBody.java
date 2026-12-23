// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aliding20230426.models;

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
 * {@link QueryUserMinutesPermissionResponseBody} extends {@link TeaModel}
 *
 * <p>QueryUserMinutesPermissionResponseBody</p>
 */
public class QueryUserMinutesPermissionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("hasPermission")
    private Boolean hasPermission;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("roleType")
    private String roleType;

    @com.aliyun.core.annotation.NameInMap("staffId")
    private String staffId;

    @com.aliyun.core.annotation.NameInMap("taskUuid")
    private String taskUuid;

    @com.aliyun.core.annotation.NameInMap("vendorRequestId")
    private String vendorRequestId;

    @com.aliyun.core.annotation.NameInMap("vendorType")
    private String vendorType;

    private QueryUserMinutesPermissionResponseBody(Builder builder) {
        this.hasPermission = builder.hasPermission;
        this.requestId = builder.requestId;
        this.roleType = builder.roleType;
        this.staffId = builder.staffId;
        this.taskUuid = builder.taskUuid;
        this.vendorRequestId = builder.vendorRequestId;
        this.vendorType = builder.vendorType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryUserMinutesPermissionResponseBody create() {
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

    /**
     * @return roleType
     */
    public String getRoleType() {
        return this.roleType;
    }

    /**
     * @return staffId
     */
    public String getStaffId() {
        return this.staffId;
    }

    /**
     * @return taskUuid
     */
    public String getTaskUuid() {
        return this.taskUuid;
    }

    /**
     * @return vendorRequestId
     */
    public String getVendorRequestId() {
        return this.vendorRequestId;
    }

    /**
     * @return vendorType
     */
    public String getVendorType() {
        return this.vendorType;
    }

    public static final class Builder {
        private Boolean hasPermission; 
        private String requestId; 
        private String roleType; 
        private String staffId; 
        private String taskUuid; 
        private String vendorRequestId; 
        private String vendorType; 

        private Builder() {
        } 

        private Builder(QueryUserMinutesPermissionResponseBody model) {
            this.hasPermission = model.hasPermission;
            this.requestId = model.requestId;
            this.roleType = model.roleType;
            this.staffId = model.staffId;
            this.taskUuid = model.taskUuid;
            this.vendorRequestId = model.vendorRequestId;
            this.vendorType = model.vendorType;
        } 

        /**
         * hasPermission.
         */
        public Builder hasPermission(Boolean hasPermission) {
            this.hasPermission = hasPermission;
            return this;
        }

        /**
         * requestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * roleType.
         */
        public Builder roleType(String roleType) {
            this.roleType = roleType;
            return this;
        }

        /**
         * staffId.
         */
        public Builder staffId(String staffId) {
            this.staffId = staffId;
            return this;
        }

        /**
         * taskUuid.
         */
        public Builder taskUuid(String taskUuid) {
            this.taskUuid = taskUuid;
            return this;
        }

        /**
         * vendorRequestId.
         */
        public Builder vendorRequestId(String vendorRequestId) {
            this.vendorRequestId = vendorRequestId;
            return this;
        }

        /**
         * vendorType.
         */
        public Builder vendorType(String vendorType) {
            this.vendorType = vendorType;
            return this;
        }

        public QueryUserMinutesPermissionResponseBody build() {
            return new QueryUserMinutesPermissionResponseBody(this);
        } 

    } 

}
