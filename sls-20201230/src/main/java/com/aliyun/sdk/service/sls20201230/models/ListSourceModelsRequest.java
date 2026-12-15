// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link ListSourceModelsRequest} extends {@link RequestModel}
 *
 * <p>ListSourceModelsRequest</p>
 */
public class ListSourceModelsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("offset")
    private Long offset;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("projectName")
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("size")
    @com.aliyun.core.annotation.Validation(maximum = 500, minimum = 1)
    private Long size;

    private ListSourceModelsRequest(Builder builder) {
        super(builder);
        this.offset = builder.offset;
        this.projectName = builder.projectName;
        this.regionId = builder.regionId;
        this.size = builder.size;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSourceModelsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return offset
     */
    public Long getOffset() {
        return this.offset;
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return size
     */
    public Long getSize() {
        return this.size;
    }

    public static final class Builder extends Request.Builder<ListSourceModelsRequest, Builder> {
        private Long offset; 
        private String projectName; 
        private String regionId; 
        private Long size; 

        private Builder() {
            super();
        } 

        private Builder(ListSourceModelsRequest request) {
            super(request);
            this.offset = request.offset;
            this.projectName = request.projectName;
            this.regionId = request.regionId;
            this.size = request.size;
        } 

        /**
         * <p>The start position of the query.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder offset(Long offset) {
            this.putQueryParameter("offset", offset);
            this.offset = offset;
            return this;
        }

        /**
         * <p>The filter keyword for the project name. It is case-insensitive and matches substrings. Passing the full name also yields a match. If not specified, the results are not filtered by project name.</p>
         * 
         * <strong>example:</strong>
         * <p>example-project</p>
         */
        public Builder projectName(String projectName) {
            this.putQueryParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The region ID used for exact filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The number of SourceModels to return per page. Valid values: 1 to 500.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder size(Long size) {
            this.putQueryParameter("size", size);
            this.size = size;
            return this;
        }

        @Override
        public ListSourceModelsRequest build() {
            return new ListSourceModelsRequest(this);
        } 

    } 

}
