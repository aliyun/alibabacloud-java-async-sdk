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
 * {@link ListSourceModelsResponseBody} extends {@link TeaModel}
 *
 * <p>ListSourceModelsResponseBody</p>
 */
public class ListSourceModelsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("count")
    private Long count;

    @com.aliyun.core.annotation.NameInMap("sourceModels")
    private java.util.List<SourceModels> sourceModels;

    @com.aliyun.core.annotation.NameInMap("total")
    private Long total;

    private ListSourceModelsResponseBody(Builder builder) {
        this.count = builder.count;
        this.sourceModels = builder.sourceModels;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSourceModelsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return count
     */
    public Long getCount() {
        return this.count;
    }

    /**
     * @return sourceModels
     */
    public java.util.List<SourceModels> getSourceModels() {
        return this.sourceModels;
    }

    /**
     * @return total
     */
    public Long getTotal() {
        return this.total;
    }

    public static final class Builder {
        private Long count; 
        private java.util.List<SourceModels> sourceModels; 
        private Long total; 

        private Builder() {
        } 

        private Builder(ListSourceModelsResponseBody model) {
            this.count = model.count;
            this.sourceModels = model.sourceModels;
            this.total = model.total;
        } 

        /**
         * <p>The number of SourceModels returned in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder count(Long count) {
            this.count = count;
            return this;
        }

        /**
         * <p>The list of models on the current page, sorted in descending order by last modified time. If no matching results are found or the page number is out of bounds, an empty array [] is returned.</p>
         */
        public Builder sourceModels(java.util.List<SourceModels> sourceModels) {
            this.sourceModels = sourceModels;
            return this;
        }

        /**
         * <p>The total number of SourceModels that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        public ListSourceModelsResponseBody build() {
            return new ListSourceModelsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListSourceModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListSourceModelsResponseBody</p>
     */
    public static class Project extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("projectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        private Project(Builder builder) {
            this.description = builder.description;
            this.projectName = builder.projectName;
            this.regionId = builder.regionId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Project create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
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

        public static final class Builder {
            private String description; 
            private String projectName; 
            private String regionId; 

            private Builder() {
            } 

            private Builder(Project model) {
                this.description = model.description;
                this.projectName = model.projectName;
                this.regionId = model.regionId;
            } 

            /**
             * <p>The description of the project.</p>
             * 
             * <strong>example:</strong>
             * <p>production logs</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the project.</p>
             * 
             * <strong>example:</strong>
             * <p>example-project</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>The region ID of the project.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            public Project build() {
                return new Project(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListSourceModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListSourceModelsResponseBody</p>
     */
    public static class SourceModels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("createTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("lastModifyTime")
        private Long lastModifyTime;

        @com.aliyun.core.annotation.NameInMap("project")
        private Project project;

        private SourceModels(Builder builder) {
            this.createTime = builder.createTime;
            this.lastModifyTime = builder.lastModifyTime;
            this.project = builder.project;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SourceModels create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
        }

        /**
         * @return lastModifyTime
         */
        public Long getLastModifyTime() {
            return this.lastModifyTime;
        }

        /**
         * @return project
         */
        public Project getProject() {
            return this.project;
        }

        public static final class Builder {
            private Long createTime; 
            private Long lastModifyTime; 
            private Project project; 

            private Builder() {
            } 

            private Builder(SourceModels model) {
                this.createTime = model.createTime;
                this.lastModifyTime = model.lastModifyTime;
                this.project = model.project;
            } 

            /**
             * <p>The creation time of the SourceModel. It is a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1786083942</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The last modified time of the SourceModel. It is a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1786087542</p>
             */
            public Builder lastModifyTime(Long lastModifyTime) {
                this.lastModifyTime = lastModifyTime;
                return this;
            }

            /**
             * <p>The basic information of the project.</p>
             */
            public Builder project(Project project) {
                this.project = project;
                return this;
            }

            public SourceModels build() {
                return new SourceModels(this);
            } 

        } 

    }
}
