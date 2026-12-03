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
 * {@link SumStorageMetricsByTypeRequest} extends {@link RequestModel}
 *
 * <p>SumStorageMetricsByTypeRequest</p>
 */
public class SumStorageMetricsByTypeRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("endDate")
    private Long endDate;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("projectNames")
    private java.util.List<String> projectNames;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("startDate")
    private Long startDate;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("statsType")
    private String statsType;

    private SumStorageMetricsByTypeRequest(Builder builder) {
        super(builder);
        this.endDate = builder.endDate;
        this.projectNames = builder.projectNames;
        this.startDate = builder.startDate;
        this.statsType = builder.statsType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SumStorageMetricsByTypeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endDate
     */
    public Long getEndDate() {
        return this.endDate;
    }

    /**
     * @return projectNames
     */
    public java.util.List<String> getProjectNames() {
        return this.projectNames;
    }

    /**
     * @return startDate
     */
    public Long getStartDate() {
        return this.startDate;
    }

    /**
     * @return statsType
     */
    public String getStatsType() {
        return this.statsType;
    }

    public static final class Builder extends Request.Builder<SumStorageMetricsByTypeRequest, Builder> {
        private Long endDate; 
        private java.util.List<String> projectNames; 
        private Long startDate; 
        private String statsType; 

        private Builder() {
            super();
        } 

        private Builder(SumStorageMetricsByTypeRequest request) {
            super(request);
            this.endDate = request.endDate;
            this.projectNames = request.projectNames;
            this.startDate = request.startDate;
            this.statsType = request.statsType;
        } 

        /**
         * <p>The end time of the statistical period. The value is a millisecond-level timestamp. This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1718590596556</p>
         */
        public Builder endDate(Long endDate) {
            this.putBodyParameter("endDate", endDate);
            this.endDate = endDate;
            return this;
        }

        /**
         * <p>The instance names.</p>
         */
        public Builder projectNames(java.util.List<String> projectNames) {
            this.putBodyParameter("projectNames", projectNames);
            this.projectNames = projectNames;
            return this;
        }

        /**
         * <p>The start time of the statistical period. The value is a millisecond-level timestamp. This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1715393576201</p>
         */
        public Builder startDate(Long startDate) {
            this.putBodyParameter("startDate", startDate);
            this.startDate = startDate;
            return this;
        }

        /**
         * <p>The statistical type. Valid values:</p>
         * <ul>
         * <li>PROJECT: instance.</li>
         * <li>STORAGE_TYPE: storage type.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PROJECT</p>
         */
        public Builder statsType(String statsType) {
            this.putBodyParameter("statsType", statsType);
            this.statsType = statsType;
            return this;
        }

        @Override
        public SumStorageMetricsByTypeRequest build() {
            return new SumStorageMetricsByTypeRequest(this);
        } 

    } 

}
