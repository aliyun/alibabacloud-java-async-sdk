// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link GetEntityPortraitStatusResponseBody} extends {@link TeaModel}
 *
 * <p>GetEntityPortraitStatusResponseBody</p>
 */
public class GetEntityPortraitStatusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("dimensions")
    private java.util.List<Dimensions> dimensions;

    @com.aliyun.core.annotation.NameInMap("failedOperations")
    private Integer failedOperations;

    @com.aliyun.core.annotation.NameInMap("hasRefreshAlert")
    private Boolean hasRefreshAlert;

    @com.aliyun.core.annotation.NameInMap("initialized")
    private Boolean initialized;

    @com.aliyun.core.annotation.NameInMap("pausedMentalModels")
    private Integer pausedMentalModels;

    @com.aliyun.core.annotation.NameInMap("pendingConsolidation")
    private Integer pendingConsolidation;

    @com.aliyun.core.annotation.NameInMap("pendingOperations")
    private Integer pendingOperations;

    @com.aliyun.core.annotation.NameInMap("totalDocuments")
    private Integer totalDocuments;

    @com.aliyun.core.annotation.NameInMap("totalNodes")
    private Integer totalNodes;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private GetEntityPortraitStatusResponseBody(Builder builder) {
        this.dimensions = builder.dimensions;
        this.failedOperations = builder.failedOperations;
        this.hasRefreshAlert = builder.hasRefreshAlert;
        this.initialized = builder.initialized;
        this.pausedMentalModels = builder.pausedMentalModels;
        this.pendingConsolidation = builder.pendingConsolidation;
        this.pendingOperations = builder.pendingOperations;
        this.totalDocuments = builder.totalDocuments;
        this.totalNodes = builder.totalNodes;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetEntityPortraitStatusResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dimensions
     */
    public java.util.List<Dimensions> getDimensions() {
        return this.dimensions;
    }

    /**
     * @return failedOperations
     */
    public Integer getFailedOperations() {
        return this.failedOperations;
    }

    /**
     * @return hasRefreshAlert
     */
    public Boolean getHasRefreshAlert() {
        return this.hasRefreshAlert;
    }

    /**
     * @return initialized
     */
    public Boolean getInitialized() {
        return this.initialized;
    }

    /**
     * @return pausedMentalModels
     */
    public Integer getPausedMentalModels() {
        return this.pausedMentalModels;
    }

    /**
     * @return pendingConsolidation
     */
    public Integer getPendingConsolidation() {
        return this.pendingConsolidation;
    }

    /**
     * @return pendingOperations
     */
    public Integer getPendingOperations() {
        return this.pendingOperations;
    }

    /**
     * @return totalDocuments
     */
    public Integer getTotalDocuments() {
        return this.totalDocuments;
    }

    /**
     * @return totalNodes
     */
    public Integer getTotalNodes() {
        return this.totalNodes;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder {
        private java.util.List<Dimensions> dimensions; 
        private Integer failedOperations; 
        private Boolean hasRefreshAlert; 
        private Boolean initialized; 
        private Integer pausedMentalModels; 
        private Integer pendingConsolidation; 
        private Integer pendingOperations; 
        private Integer totalDocuments; 
        private Integer totalNodes; 
        private String workspace; 

        private Builder() {
        } 

        private Builder(GetEntityPortraitStatusResponseBody model) {
            this.dimensions = model.dimensions;
            this.failedOperations = model.failedOperations;
            this.hasRefreshAlert = model.hasRefreshAlert;
            this.initialized = model.initialized;
            this.pausedMentalModels = model.pausedMentalModels;
            this.pendingConsolidation = model.pendingConsolidation;
            this.pendingOperations = model.pendingOperations;
            this.totalDocuments = model.totalDocuments;
            this.totalNodes = model.totalNodes;
            this.workspace = model.workspace;
        } 

        /**
         * <p>The refresh status of each cognitive dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;dimension&quot;:&quot;infrastructure&quot;,&quot;isStale&quot;:false,&quot;lastRefreshedAt&quot;:&quot;2026-12-01T06:00:00Z&quot;,&quot;lastRefreshFailedAt&quot;:null}]</p>
         */
        public Builder dimensions(java.util.List<Dimensions> dimensions) {
            this.dimensions = dimensions;
            return this;
        }

        /**
         * <p>The number of failed operations.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder failedOperations(Integer failedOperations) {
            this.failedOperations = failedOperations;
            return this;
        }

        /**
         * <p>Specifies whether a refresh failure alert exists.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder hasRefreshAlert(Boolean hasRefreshAlert) {
            this.hasRefreshAlert = hasRefreshAlert;
            return this;
        }

        /**
         * <p>Specifies whether the portrait template is ready.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder initialized(Boolean initialized) {
            this.initialized = initialized;
            return this;
        }

        /**
         * <p>The number of portraits with paused refresh.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder pausedMentalModels(Integer pausedMentalModels) {
            this.pausedMentalModels = pausedMentalModels;
            return this;
        }

        /**
         * <p>The number of updates pending consolidation.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder pendingConsolidation(Integer pendingConsolidation) {
            this.pendingConsolidation = pendingConsolidation;
            return this;
        }

        /**
         * <p>The number of pending operations.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder pendingOperations(Integer pendingOperations) {
            this.pendingOperations = pendingOperations;
            return this;
        }

        /**
         * <p>The number of documents.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder totalDocuments(Integer totalDocuments) {
            this.totalDocuments = totalDocuments;
            return this;
        }

        /**
         * <p>The number of fact nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        public Builder totalNodes(Integer totalNodes) {
            this.totalNodes = totalNodes;
            return this;
        }

        /**
         * <p>The workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>prod-cn-beijing</p>
         */
        public Builder workspace(String workspace) {
            this.workspace = workspace;
            return this;
        }

        public GetEntityPortraitStatusResponseBody build() {
            return new GetEntityPortraitStatusResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetEntityPortraitStatusResponseBody} extends {@link TeaModel}
     *
     * <p>GetEntityPortraitStatusResponseBody</p>
     */
    public static class Dimensions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("dimension")
        private String dimension;

        @com.aliyun.core.annotation.NameInMap("isStale")
        private Boolean isStale;

        @com.aliyun.core.annotation.NameInMap("lastRefreshFailedAt")
        private String lastRefreshFailedAt;

        @com.aliyun.core.annotation.NameInMap("lastRefreshedAt")
        private String lastRefreshedAt;

        private Dimensions(Builder builder) {
            this.dimension = builder.dimension;
            this.isStale = builder.isStale;
            this.lastRefreshFailedAt = builder.lastRefreshFailedAt;
            this.lastRefreshedAt = builder.lastRefreshedAt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Dimensions create() {
            return builder().build();
        }

        /**
         * @return dimension
         */
        public String getDimension() {
            return this.dimension;
        }

        /**
         * @return isStale
         */
        public Boolean getIsStale() {
            return this.isStale;
        }

        /**
         * @return lastRefreshFailedAt
         */
        public String getLastRefreshFailedAt() {
            return this.lastRefreshFailedAt;
        }

        /**
         * @return lastRefreshedAt
         */
        public String getLastRefreshedAt() {
            return this.lastRefreshedAt;
        }

        public static final class Builder {
            private String dimension; 
            private Boolean isStale; 
            private String lastRefreshFailedAt; 
            private String lastRefreshedAt; 

            private Builder() {
            } 

            private Builder(Dimensions model) {
                this.dimension = model.dimension;
                this.isStale = model.isStale;
                this.lastRefreshFailedAt = model.lastRefreshFailedAt;
                this.lastRefreshedAt = model.lastRefreshedAt;
            } 

            /**
             * <p>The dimension identifier.</p>
             * 
             * <strong>example:</strong>
             * <p>infrastructure</p>
             */
            public Builder dimension(String dimension) {
                this.dimension = dimension;
                return this;
            }

            /**
             * <p>Specifies whether the portrait is stale.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isStale(Boolean isStale) {
                this.isStale = isStale;
                return this;
            }

            /**
             * <p>The time of the last refresh failure. The value is null if there are no failure records.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T06:00:00Z</p>
             */
            public Builder lastRefreshFailedAt(String lastRefreshFailedAt) {
                this.lastRefreshFailedAt = lastRefreshFailedAt;
                return this;
            }

            /**
             * <p>The time of the last refresh. The value is null if the portrait has not been refreshed.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T06:00:00Z</p>
             */
            public Builder lastRefreshedAt(String lastRefreshedAt) {
                this.lastRefreshedAt = lastRefreshedAt;
                return this;
            }

            public Dimensions build() {
                return new Dimensions(this);
            } 

        } 

    }
}
