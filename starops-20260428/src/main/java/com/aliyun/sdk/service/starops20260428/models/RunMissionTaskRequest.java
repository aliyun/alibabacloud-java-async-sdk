// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starops20260428.models;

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
 * {@link RunMissionTaskRequest} extends {@link RequestModel}
 *
 * <p>RunMissionTaskRequest</p>
 */
public class RunMissionTaskRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String name;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("blueprintId")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String blueprintId;

    private RunMissionTaskRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.blueprintId = builder.blueprintId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RunMissionTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return blueprintId
     */
    public String getBlueprintId() {
        return this.blueprintId;
    }

    public static final class Builder extends Request.Builder<RunMissionTaskRequest, Builder> {
        private String name; 
        private String blueprintId; 

        private Builder() {
            super();
        } 

        private Builder(RunMissionTaskRequest request) {
            super(request);
            this.name = request.name;
            this.blueprintId = request.blueprintId;
        } 

        /**
         * <p>The name of the Mission. The name can contain lowercase letters, digits, hyphens (-), and underscores (_). It must start with a lowercase letter or a digit and can be up to 64 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>daily-ops-mission</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The unique identifier of the blueprint to be run, which corresponds to the ID of an enabled blueprint in the Mission.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cron-daily-check</p>
         */
        public Builder blueprintId(String blueprintId) {
            this.putPathParameter("blueprintId", blueprintId);
            this.blueprintId = blueprintId;
            return this;
        }

        @Override
        public RunMissionTaskRequest build() {
            return new RunMissionTaskRequest(this);
        } 

    } 

}
