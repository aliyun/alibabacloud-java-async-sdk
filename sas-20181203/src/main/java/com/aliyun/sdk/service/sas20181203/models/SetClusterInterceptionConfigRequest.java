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
 * {@link SetClusterInterceptionConfigRequest} extends {@link RequestModel}
 *
 * <p>SetClusterInterceptionConfigRequest</p>
 */
public class SetClusterInterceptionConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClusterIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clusterIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SwitchOn")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer switchOn;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SwitchType")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer switchType;

    private SetClusterInterceptionConfigRequest(Builder builder) {
        super(builder);
        this.clusterIds = builder.clusterIds;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.switchOn = builder.switchOn;
        this.switchType = builder.switchType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetClusterInterceptionConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clusterIds
     */
    public String getClusterIds() {
        return this.clusterIds;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return switchOn
     */
    public Integer getSwitchOn() {
        return this.switchOn;
    }

    /**
     * @return switchType
     */
    public Integer getSwitchType() {
        return this.switchType;
    }

    public static final class Builder extends Request.Builder<SetClusterInterceptionConfigRequest, Builder> {
        private String clusterIds; 
        private Long resourceDirectoryAccountId; 
        private Integer switchOn; 
        private Integer switchType; 

        private Builder() {
            super();
        } 

        private Builder(SetClusterInterceptionConfigRequest request) {
            super(request);
            this.clusterIds = request.clusterIds;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.switchOn = request.switchOn;
            this.switchType = request.switchType;
        } 

        /**
         * <p>The cluster IDs. Separate multiple cluster IDs with commas (,).</p>
         * <blockquote>
         * <p>You can call the <a href="~~ListClusterInterceptionConfig~~">ListClusterInterceptionConfig</a> operation to retrieve this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c60b77fe62093480db6164a3c2fa****</p>
         */
        public Builder clusterIds(String clusterIds) {
            this.putQueryParameter("ClusterIds", clusterIds);
            this.clusterIds = clusterIds;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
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
         * <p>The operation to perform on the switch. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Enable.</li>
         * <li><strong>0</strong>: Disable.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder switchOn(Integer switchOn) {
            this.putQueryParameter("SwitchOn", switchOn);
            this.switchOn = switchOn;
            return this;
        }

        /**
         * <p>The type of the switch to configure. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Interception feature switch.</li>
         * <li><strong>1</strong>: Interception type switch.</li>
         * <li><strong>2</strong>: Interception history switch.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder switchType(Integer switchType) {
            this.putQueryParameter("SwitchType", switchType);
            this.switchType = switchType;
            return this;
        }

        @Override
        public SetClusterInterceptionConfigRequest build() {
            return new SetClusterInterceptionConfigRequest(this);
        } 

    } 

}
