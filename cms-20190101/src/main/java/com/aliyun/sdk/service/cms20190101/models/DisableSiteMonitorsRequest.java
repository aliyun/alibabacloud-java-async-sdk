// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link DisableSiteMonitorsRequest} extends {@link RequestModel}
 *
 * <p>DisableSiteMonitorsRequest</p>
 */
public class DisableSiteMonitorsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskIds;

    private DisableSiteMonitorsRequest(Builder builder) {
        super(builder);
        this.dryRun = builder.dryRun;
        this.taskIds = builder.taskIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DisableSiteMonitorsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return taskIds
     */
    public String getTaskIds() {
        return this.taskIds;
    }

    public static final class Builder extends Request.Builder<DisableSiteMonitorsRequest, Builder> {
        private Boolean dryRun; 
        private String taskIds; 

        private Builder() {
            super();
        } 

        private Builder(DisableSiteMonitorsRequest request) {
            super(request);
            this.dryRun = request.dryRun;
            this.taskIds = request.taskIds;
        } 

        /**
         * <p>Specifies whether to perform a dry run. Valid values:</p>
         * <ul>
         * <li>true: performs a dry run. The system validates parameters, permissions, resources, quotas, and dependencies. No resources are created or modified, and no probes, billing, or notifications are triggered. If the validation passes, an HTTP 400 error with the DryRunOperation code is returned. If the validation fails, the actual business error is returned.</li>
         * <li>false: performs the actual operation.
         * Default value: false.</li>
         * </ul>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The IDs of the site monitoring tasks. Separate multiple IDs with commas (,).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>49f7b317-7645-4cc9-94fd-ea42e522****,49f7b317-7645-4cc9-94fd-ea42e522****</p>
         */
        public Builder taskIds(String taskIds) {
            this.putQueryParameter("TaskIds", taskIds);
            this.taskIds = taskIds;
            return this;
        }

        @Override
        public DisableSiteMonitorsRequest build() {
            return new DisableSiteMonitorsRequest(this);
        } 

    } 

}
