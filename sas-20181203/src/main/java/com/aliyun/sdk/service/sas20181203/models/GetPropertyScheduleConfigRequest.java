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
 * {@link GetPropertyScheduleConfigRequest} extends {@link RequestModel}
 *
 * <p>GetPropertyScheduleConfigRequest</p>
 */
public class GetPropertyScheduleConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Uuid")
    private String uuid;

    private GetPropertyScheduleConfigRequest(Builder builder) {
        super(builder);
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.type = builder.type;
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPropertyScheduleConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    public static final class Builder extends Request.Builder<GetPropertyScheduleConfigRequest, Builder> {
        private Long resourceDirectoryAccountId; 
        private String type; 
        private String uuid; 

        private Builder() {
            super();
        } 

        private Builder(GetPropertyScheduleConfigRequest request) {
            super(request);
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.type = request.type;
            this.uuid = request.uuid;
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
         * <p>The type of the Asset Fingerprints for which the automatic collection frequency is configured. Valid values:</p>
         * <ul>
         * <li><strong>scheduler_port_period</strong>: listening ports</li>
         * <li><strong>scheduler_process_period</strong>: running processes</li>
         * <li><strong>scheduler_account_period</strong>: account assets</li>
         * <li><strong>scheduler_software_period</strong>: software assets</li>
         * <li><strong>scheduler_cron_period</strong>: scheduled nodes</li>
         * <li><strong>scheduler_sca_period</strong>: middleware</li>
         * <li><strong>scheduler_autorun_period</strong>: startup items</li>
         * <li><strong>scheduler_lkm_period</strong>: kernel modules</li>
         * <li><strong>scheduler_sca_proxy_period</strong>: web sites</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>scheduler_sca_period</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>The UUID of the server to query.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>50d213b4-3a35-427a-b8a5-04b0c7e1****</p>
         */
        public Builder uuid(String uuid) {
            this.putQueryParameter("Uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        @Override
        public GetPropertyScheduleConfigRequest build() {
            return new GetPropertyScheduleConfigRequest(this);
        } 

    } 

}
