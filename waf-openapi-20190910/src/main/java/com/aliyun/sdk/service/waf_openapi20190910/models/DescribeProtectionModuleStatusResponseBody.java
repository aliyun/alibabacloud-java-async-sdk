// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20190910.models;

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
 * {@link DescribeProtectionModuleStatusResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeProtectionModuleStatusResponseBody</p>
 */
public class DescribeProtectionModuleStatusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ModuleStatus")
    private Integer moduleStatus;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeProtectionModuleStatusResponseBody(Builder builder) {
        this.moduleStatus = builder.moduleStatus;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeProtectionModuleStatusResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return moduleStatus
     */
    public Integer getModuleStatus() {
        return this.moduleStatus;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Integer moduleStatus; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeProtectionModuleStatusResponseBody model) {
            this.moduleStatus = model.moduleStatus;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The enabling status of the protection feature module. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: The feature module is disabled.</li>
         * <li><strong>1</strong>: The feature module is enabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder moduleStatus(Integer moduleStatus) {
            this.moduleStatus = moduleStatus;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>D7861F61-5B61-46CE-A47C-6B19160D5EB0</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeProtectionModuleStatusResponseBody build() {
            return new DescribeProtectionModuleStatusResponseBody(this);
        } 

    } 

}
