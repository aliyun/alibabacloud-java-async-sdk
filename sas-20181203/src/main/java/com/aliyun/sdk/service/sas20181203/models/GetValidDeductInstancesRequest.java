// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link GetValidDeductInstancesRequest} extends {@link RequestModel}
 *
 * <p>GetValidDeductInstancesRequest</p>
 */
public class GetValidDeductInstancesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Modules")
    private String modules;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private Integer status;

    private GetValidDeductInstancesRequest(Builder builder) {
        super(builder);
        this.instanceId = builder.instanceId;
        this.modules = builder.modules;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetValidDeductInstancesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return modules
     */
    public String getModules() {
        return this.modules;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return status
     */
    public Integer getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<GetValidDeductInstancesRequest, Builder> {
        private String instanceId; 
        private String modules; 
        private Long resourceDirectoryAccountId; 
        private Integer status; 

        private Builder() {
            super();
        } 

        private Builder(GetValidDeductInstancesRequest request) {
            super(request);
            this.instanceId = request.instanceId;
            this.modules = request.modules;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.status = request.status;
        } 

        /**
         * <p>Instance ID of the resource plan instance. You can call the <a href="https://www.alibabacloud.com/help/en/user-center/developer-reference/api-bssopenapi-2017-12-14-queryresourcepackageinstances">QueryResourcePackageInstances</a> operation to query instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sas_cspm_dp_cn-***80001</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The code of the resource plan name. Valid values:</p>
         * <ul>
         * <li><strong>sas_vul_dp_cn</strong>: vulnerability resource plan</li>
         * <li><strong>sas_cspm_dp_cn</strong>: CSPM resource plan</li>
         * <li><strong>sas_viruspackage_dp_cn</strong>: Anti-virus Edition resource plan</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>sas_vul_dp_cn</p>
         */
        public Builder modules(String modules) {
            this.putQueryParameter("Modules", modules);
            this.modules = modules;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder. The ID is an Alibaba Cloud account ID.</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The status of the resource plan. Default value: valid. This parameter cannot be modified.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder status(Integer status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public GetValidDeductInstancesRequest build() {
            return new GetValidDeductInstancesRequest(this);
        } 

    } 

}
