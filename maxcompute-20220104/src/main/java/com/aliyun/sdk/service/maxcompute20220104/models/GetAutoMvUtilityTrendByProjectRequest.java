// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetAutoMvUtilityTrendByProjectRequest} extends {@link RequestModel}
 *
 * <p>GetAutoMvUtilityTrendByProjectRequest</p>
 */
public class GetAutoMvUtilityTrendByProjectRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("project")
    @com.aliyun.core.annotation.Validation(required = true)
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("from")
    @com.aliyun.core.annotation.Validation(required = true)
    private String from;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("isAccumulate")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean isAccumulate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("to")
    @com.aliyun.core.annotation.Validation(required = true)
    private String to;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    private GetAutoMvUtilityTrendByProjectRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.from = builder.from;
        this.isAccumulate = builder.isAccumulate;
        this.to = builder.to;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAutoMvUtilityTrendByProjectRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return from
     */
    public String getFrom() {
        return this.from;
    }

    /**
     * @return isAccumulate
     */
    public Boolean getIsAccumulate() {
        return this.isAccumulate;
    }

    /**
     * @return to
     */
    public String getTo() {
        return this.to;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<GetAutoMvUtilityTrendByProjectRequest, Builder> {
        private String project; 
        private String from; 
        private Boolean isAccumulate; 
        private String to; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(GetAutoMvUtilityTrendByProjectRequest request) {
            super(request);
            this.project = request.project;
            this.from = request.from;
            this.isAccumulate = request.isAccumulate;
            this.to = request.to;
            this.type = request.type;
        } 

        /**
         * <p>The name of the MaxCompute project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder project(String project) {
            this.putPathParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The start date of the statistical period in yyyyMMdd format, inclusive.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20260101</p>
         */
        public Builder from(String from) {
            this.putQueryParameter("from", from);
            this.from = from;
            return this;
        }

        /**
         * <p>Specifies whether to display cumulative metrics. For costStorage, daily values are always returned.</p>
         * <p>This parameter is required.</p>
         */
        public Builder isAccumulate(Boolean isAccumulate) {
            this.putQueryParameter("isAccumulate", isAccumulate);
            this.isAccumulate = isAccumulate;
            return this;
        }

        /**
         * <p>The end date of the statistical period in yyyyMMdd format, inclusive. This date cannot be earlier than the value of from.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20260107</p>
         */
        public Builder to(String to) {
            this.putQueryParameter("to", to);
            this.to = to;
            return this;
        }

        /**
         * <p>The trend metric. Valid values: count: the number of hits. savedCu: the saved CUs. savedCalculation: the saved compute volume. savedTime: the saved duration. costStorage: the occupied storage capacity. savedBill: the saved compute costs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>count</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("type", type);
            this.type = type;
            return this;
        }

        @Override
        public GetAutoMvUtilityTrendByProjectRequest build() {
            return new GetAutoMvUtilityTrendByProjectRequest(this);
        } 

    } 

}
