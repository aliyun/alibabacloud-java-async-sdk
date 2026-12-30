// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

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
 * {@link GetDashboardResponseBody} extends {@link TeaModel}
 *
 * <p>GetDashboardResponseBody</p>
 */
public class GetDashboardResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ChangeOrigin")
    private String changeOrigin;

    @com.aliyun.core.annotation.NameInMap("CommitMessage")
    private String commitMessage;

    @com.aliyun.core.annotation.NameInMap("Content")
    private String content;

    @com.aliyun.core.annotation.NameInMap("Dashboard")
    private Dashboard dashboard;

    @com.aliyun.core.annotation.NameInMap("DataUpdateTime")
    private Long dataUpdateTime;

    @com.aliyun.core.annotation.NameInMap("FilterValues")
    private String filterValues;

    @com.aliyun.core.annotation.NameInMap("Filters")
    private String filters;

    @com.aliyun.core.annotation.NameInMap("GmtCreate")
    private Long gmtCreate;

    @com.aliyun.core.annotation.NameInMap("HasUnpublishedChanges")
    private Boolean hasUnpublishedChanges;

    @com.aliyun.core.annotation.NameInMap("InsightSlots")
    private String insightSlots;

    @com.aliyun.core.annotation.NameInMap("Permission")
    private String permission;

    @com.aliyun.core.annotation.NameInMap("PublishedVersion")
    private String publishedVersion;

    @com.aliyun.core.annotation.NameInMap("Queries")
    private java.util.List<Queries> queries;

    @com.aliyun.core.annotation.NameInMap("RefreshIntervalSeconds")
    private Integer refreshIntervalSeconds;

    @com.aliyun.core.annotation.NameInMap("RefreshPolicy")
    private String refreshPolicy;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RestoredFromVersion")
    private String restoredFromVersion;

    @com.aliyun.core.annotation.NameInMap("Source")
    private String source;

    @com.aliyun.core.annotation.NameInMap("TimeZone")
    private String timeZone;

    @com.aliyun.core.annotation.NameInMap("Version")
    private String version;

    @com.aliyun.core.annotation.NameInMap("ViewMode")
    private String viewMode;

    private GetDashboardResponseBody(Builder builder) {
        this.changeOrigin = builder.changeOrigin;
        this.commitMessage = builder.commitMessage;
        this.content = builder.content;
        this.dashboard = builder.dashboard;
        this.dataUpdateTime = builder.dataUpdateTime;
        this.filterValues = builder.filterValues;
        this.filters = builder.filters;
        this.gmtCreate = builder.gmtCreate;
        this.hasUnpublishedChanges = builder.hasUnpublishedChanges;
        this.insightSlots = builder.insightSlots;
        this.permission = builder.permission;
        this.publishedVersion = builder.publishedVersion;
        this.queries = builder.queries;
        this.refreshIntervalSeconds = builder.refreshIntervalSeconds;
        this.refreshPolicy = builder.refreshPolicy;
        this.requestId = builder.requestId;
        this.restoredFromVersion = builder.restoredFromVersion;
        this.source = builder.source;
        this.timeZone = builder.timeZone;
        this.version = builder.version;
        this.viewMode = builder.viewMode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDashboardResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return changeOrigin
     */
    public String getChangeOrigin() {
        return this.changeOrigin;
    }

    /**
     * @return commitMessage
     */
    public String getCommitMessage() {
        return this.commitMessage;
    }

    /**
     * @return content
     */
    public String getContent() {
        return this.content;
    }

    /**
     * @return dashboard
     */
    public Dashboard getDashboard() {
        return this.dashboard;
    }

    /**
     * @return dataUpdateTime
     */
    public Long getDataUpdateTime() {
        return this.dataUpdateTime;
    }

    /**
     * @return filterValues
     */
    public String getFilterValues() {
        return this.filterValues;
    }

    /**
     * @return filters
     */
    public String getFilters() {
        return this.filters;
    }

    /**
     * @return gmtCreate
     */
    public Long getGmtCreate() {
        return this.gmtCreate;
    }

    /**
     * @return hasUnpublishedChanges
     */
    public Boolean getHasUnpublishedChanges() {
        return this.hasUnpublishedChanges;
    }

    /**
     * @return insightSlots
     */
    public String getInsightSlots() {
        return this.insightSlots;
    }

    /**
     * @return permission
     */
    public String getPermission() {
        return this.permission;
    }

    /**
     * @return publishedVersion
     */
    public String getPublishedVersion() {
        return this.publishedVersion;
    }

    /**
     * @return queries
     */
    public java.util.List<Queries> getQueries() {
        return this.queries;
    }

    /**
     * @return refreshIntervalSeconds
     */
    public Integer getRefreshIntervalSeconds() {
        return this.refreshIntervalSeconds;
    }

    /**
     * @return refreshPolicy
     */
    public String getRefreshPolicy() {
        return this.refreshPolicy;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return restoredFromVersion
     */
    public String getRestoredFromVersion() {
        return this.restoredFromVersion;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    /**
     * @return timeZone
     */
    public String getTimeZone() {
        return this.timeZone;
    }

    /**
     * @return version
     */
    public String getVersion() {
        return this.version;
    }

    /**
     * @return viewMode
     */
    public String getViewMode() {
        return this.viewMode;
    }

    public static final class Builder {
        private String changeOrigin; 
        private String commitMessage; 
        private String content; 
        private Dashboard dashboard; 
        private Long dataUpdateTime; 
        private String filterValues; 
        private String filters; 
        private Long gmtCreate; 
        private Boolean hasUnpublishedChanges; 
        private String insightSlots; 
        private String permission; 
        private String publishedVersion; 
        private java.util.List<Queries> queries; 
        private Integer refreshIntervalSeconds; 
        private String refreshPolicy; 
        private String requestId; 
        private String restoredFromVersion; 
        private String source; 
        private String timeZone; 
        private String version; 
        private String viewMode; 

        private Builder() {
        } 

        private Builder(GetDashboardResponseBody model) {
            this.changeOrigin = model.changeOrigin;
            this.commitMessage = model.commitMessage;
            this.content = model.content;
            this.dashboard = model.dashboard;
            this.dataUpdateTime = model.dataUpdateTime;
            this.filterValues = model.filterValues;
            this.filters = model.filters;
            this.gmtCreate = model.gmtCreate;
            this.hasUnpublishedChanges = model.hasUnpublishedChanges;
            this.insightSlots = model.insightSlots;
            this.permission = model.permission;
            this.publishedVersion = model.publishedVersion;
            this.queries = model.queries;
            this.refreshIntervalSeconds = model.refreshIntervalSeconds;
            this.refreshPolicy = model.refreshPolicy;
            this.requestId = model.requestId;
            this.restoredFromVersion = model.restoredFromVersion;
            this.source = model.source;
            this.timeZone = model.timeZone;
            this.version = model.version;
            this.viewMode = model.viewMode;
        } 

        /**
         * <p>The change source.</p>
         * 
         * <strong>example:</strong>
         * <p>MANUAL</p>
         */
        public Builder changeOrigin(String changeOrigin) {
            this.changeOrigin = changeOrigin;
            return this;
        }

        /**
         * <p>The commit message for the version.</p>
         * 
         * <strong>example:</strong>
         * <p>Initialize revenue dashboard</p>
         */
        public Builder commitMessage(String commitMessage) {
            this.commitMessage = commitMessage;
            return this;
        }

        /**
         * <p>The secure runtime payload compiled by the server, which is returned when IncludeContent=true. It includes the htmlSource object, validated insight snippets, and contentHash. For the specific structure, refer to the supplementary description of response parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;protocolVersion&quot;:1,&quot;contentHash&quot;:&quot;0123456789abcdef&quot;,&quot;htmlSource&quot;:{&quot;html&quot;:&quot;<!doctype html><html><head><title>Dashboard</title>&lt;script src=&quot;<a href="https://cdn.tailwindcss.com%5C%22%3E">https://cdn.tailwindcss.com\&quot;&gt;</a></script></head><body>&lt;main data-ada-node-id=&quot;root&quot;&gt;<h1>Revenue Overview Dashboard</h1></main></body></html>&quot;,&quot;queries&quot;:{&quot;q_revenue_daily&quot;:{&quot;queryId&quot;:&quot;q_revenue_daily&quot;,&quot;allowedFields&quot;:[&quot;dt&quot;,&quot;revenue&quot;]}}}}</p>
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * <p>The dashboard metadata object, including the current permission and the concurrency control revision Revision.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;DashboardId&quot;:&quot;dash_0123456789abcdef0123456789abcdef&quot;,&quot;Name&quot;:&quot;revenue-dashboard&quot;,&quot;Title&quot;:&quot;Revenue Overview Dashboard&quot;,&quot;Description&quot;:&quot;Displays daily revenue and order trends for core channels.&quot;,&quot;LatestVersion&quot;:&quot;2&quot;,&quot;PublishedVersion&quot;:&quot;1&quot;,&quot;Permission&quot;:&quot;OWNER&quot;,&quot;Revision&quot;:&quot;dash_0123456789abcdef0123456789abcdef.2&quot;,&quot;GmtCreate&quot;:1795140000000,&quot;GmtModified&quot;:1795140300000}</p>
         */
        public Builder dashboard(Dashboard dashboard) {
            this.dashboard = dashboard;
            return this;
        }

        /**
         * <p>The data update time.</p>
         * 
         * <strong>example:</strong>
         * <p>1795140360000</p>
         */
        public Builder dataUpdateTime(Long dataUpdateTime) {
            this.dataUpdateTime = dataUpdateTime;
            return this;
        }

        /**
         * <p>The JSON string for the confirmed filter values.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder filterValues(String filterValues) {
            this.filterValues = filterValues;
            return this;
        }

        /**
         * <p>The JSON string for the global filter definition.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder filters(String filters) {
            this.filters = filters;
            return this;
        }

        /**
         * <p>The time when the version was created.</p>
         * 
         * <strong>example:</strong>
         * <p>1795140000000</p>
         */
        public Builder gmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }

        /**
         * <p>Indicates whether unpublished changes exist.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder hasUnpublishedChanges(Boolean hasUnpublishedChanges) {
            this.hasUnpublishedChanges = hasUnpublishedChanges;
            return this;
        }

        /**
         * <p>The JSON string for the insight slot configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        public Builder insightSlots(String insightSlots) {
            this.insightSlots = insightSlots;
            return this;
        }

        /**
         * <p>The current permission.</p>
         * 
         * <strong>example:</strong>
         * <p>OWNER</p>
         */
        public Builder permission(String permission) {
            this.permission = permission;
            return this;
        }

        /**
         * <p>The current published version number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder publishedVersion(String publishedVersion) {
            this.publishedVersion = publishedVersion;
            return this;
        }

        /**
         * <p>The list of query configurations and pinned references.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;QueryId&quot;:&quot;q_revenue_daily&quot;,&quot;FilterBindings&quot;:[{&quot;filterId&quot;:&quot;region&quot;,&quot;paramName&quot;:&quot;region&quot;}],&quot;OutputContract&quot;:{&quot;mode&quot;:&quot;STRICT&quot;,&quot;columns&quot;:[{&quot;name&quot;:&quot;revenue&quot;,&quot;physicalType&quot;:&quot;DECIMAL&quot;,&quot;nullable&quot;:false,&quot;role&quot;:&quot;MEASURE&quot;}]},&quot;PinnedExecutionId&quot;:&quot;dqe_exampleOpaqueExecutionToken01&quot;,&quot;PinnedFinishedAt&quot;:1795140270000,&quot;DataUpdateTime&quot;:1795140360000}]</p>
         */
        public Builder queries(java.util.List<Queries> queries) {
            this.queries = queries;
            return this;
        }

        /**
         * <p>The refresh interval in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder refreshIntervalSeconds(Integer refreshIntervalSeconds) {
            this.refreshIntervalSeconds = refreshIntervalSeconds;
            return this;
        }

        /**
         * <p>The refresh policy.</p>
         * 
         * <strong>example:</strong>
         * <p>INTERVAL</p>
         */
        public Builder refreshPolicy(String refreshPolicy) {
            this.refreshPolicy = refreshPolicy;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The source version number for the restoration.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder restoredFromVersion(String restoredFromVersion) {
            this.restoredFromVersion = restoredFromVersion;
            return this;
        }

        /**
         * <p>The JSON string for the author source code.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;schemaVersion&quot;:2,&quot;changeOrigin&quot;:&quot;MANUAL&quot;,&quot;html&quot;:&quot;<!doctype html><html><head><title>Dashboard</title>&lt;script src=&quot;<a href="https://cdn.tailwindcss.com%5C%22%3E">https://cdn.tailwindcss.com\&quot;&gt;</a></script></head><body>&lt;main data-ada-node-id=&quot;root&quot;&gt;<h1>Revenue Overview Dashboard</h1></main></body></html>&quot;,&quot;descriptor&quot;:{&quot;metadata&quot;:{&quot;timeZone&quot;:&quot;Asia/Shanghai&quot;,&quot;viewMode&quot;:&quot;snapshot&quot;},&quot;theme&quot;:{&quot;themeId&quot;:&quot;operating-ledger&quot;,&quot;themeVersion&quot;:1,&quot;colorMode&quot;:&quot;LIGHT&quot;},&quot;filters&quot;:[],&quot;queries&quot;:[],&quot;analysis&quot;:{&quot;modules&quot;:[]},&quot;insightSlots&quot;:[]}}</p>
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        /**
         * <p>The time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        public Builder timeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }

        /**
         * <p>The actual returned version number.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder version(String version) {
            this.version = version;
            return this;
        }

        /**
         * <p>The view mode.</p>
         * 
         * <strong>example:</strong>
         * <p>SNAPSHOT</p>
         */
        public Builder viewMode(String viewMode) {
            this.viewMode = viewMode;
            return this;
        }

        public GetDashboardResponseBody build() {
            return new GetDashboardResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetDashboardResponseBody} extends {@link TeaModel}
     *
     * <p>GetDashboardResponseBody</p>
     */
    public static class Dashboard extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DashboardId")
        private String dashboardId;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private Long gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private Long gmtModified;

        @com.aliyun.core.annotation.NameInMap("LatestVersion")
        private String latestVersion;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Permission")
        private String permission;

        @com.aliyun.core.annotation.NameInMap("PublishedVersion")
        private String publishedVersion;

        @com.aliyun.core.annotation.NameInMap("Revision")
        private String revision;

        @com.aliyun.core.annotation.NameInMap("ThumbnailUrl")
        private String thumbnailUrl;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        private Dashboard(Builder builder) {
            this.dashboardId = builder.dashboardId;
            this.description = builder.description;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.latestVersion = builder.latestVersion;
            this.name = builder.name;
            this.permission = builder.permission;
            this.publishedVersion = builder.publishedVersion;
            this.revision = builder.revision;
            this.thumbnailUrl = builder.thumbnailUrl;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Dashboard create() {
            return builder().build();
        }

        /**
         * @return dashboardId
         */
        public String getDashboardId() {
            return this.dashboardId;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return gmtCreate
         */
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public Long getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return latestVersion
         */
        public String getLatestVersion() {
            return this.latestVersion;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return permission
         */
        public String getPermission() {
            return this.permission;
        }

        /**
         * @return publishedVersion
         */
        public String getPublishedVersion() {
            return this.publishedVersion;
        }

        /**
         * @return revision
         */
        public String getRevision() {
            return this.revision;
        }

        /**
         * @return thumbnailUrl
         */
        public String getThumbnailUrl() {
            return this.thumbnailUrl;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private String dashboardId; 
            private String description; 
            private Long gmtCreate; 
            private Long gmtModified; 
            private String latestVersion; 
            private String name; 
            private String permission; 
            private String publishedVersion; 
            private String revision; 
            private String thumbnailUrl; 
            private String title; 

            private Builder() {
            } 

            private Builder(Dashboard model) {
                this.dashboardId = model.dashboardId;
                this.description = model.description;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.latestVersion = model.latestVersion;
                this.name = model.name;
                this.permission = model.permission;
                this.publishedVersion = model.publishedVersion;
                this.revision = model.revision;
                this.thumbnailUrl = model.thumbnailUrl;
                this.title = model.title;
            } 

            /**
             * <p>The unique identifier of the dashboard.</p>
             * 
             * <strong>example:</strong>
             * <p>dash_0123456789abcdef0123456789abcdef</p>
             */
            public Builder dashboardId(String dashboardId) {
                this.dashboardId = dashboardId;
                return this;
            }

            /**
             * <p>The description of the dashboard. It can be up to 2,000 characters in length. If not set, an empty string is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>Displays daily revenue and order trends for core channels</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The time when the dashboard was created. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1795140000000</p>
             */
            public Builder gmtCreate(Long gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The time when the dashboard was last modified. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1795140300000</p>
             */
            public Builder gmtModified(Long gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The latest saved version number of the dashboard, which monotonically increases starting from 1.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder latestVersion(String latestVersion) {
                this.latestVersion = latestVersion;
                return this;
            }

            /**
             * <p>The URL name of the dashboard. It must be unique within the same tenant, contain only lowercase letters, digits, underscores, and hyphens, and be 1 to 128 characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>revenue-dashboard</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The permission level of the current caller for the dashboard. Valid values: OWNER (owner, including the override permission of the primary account administrator), EDIT (editable), and READ (read-only).</p>
             * 
             * <strong>example:</strong>
             * <p>OWNER</p>
             */
            public Builder permission(String permission) {
                this.permission = permission;
                return this;
            }

            /**
             * <p>The currently published version number. This field is not returned if the dashboard has not been published.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder publishedVersion(String publishedVersion) {
                this.publishedVersion = publishedVersion;
                return this;
            }

            /**
             * <p>The concurrency control revision of the dashboard, which is an opaque string. You must pass this value as is to ExpectedRevision when performing subsequent write operations.</p>
             * 
             * <strong>example:</strong>
             * <p>dash_0123456789abcdef0123456789abcdef.2</p>
             */
            public Builder revision(String revision) {
                this.revision = revision;
                return this;
            }

            /**
             * <p>The temporary signed access URL for the dashboard thumbnail (WebP image, recommended size 1200×630, no pixel size limit on the server). This field is not returned if the thumbnail has not been generated. In standard metadata and list queries, the <code>READ</code> role only reads the published version, while the <code>OWNER</code> or <code>EDIT</code> role prioritizes the latest version and falls back to the published version if the image is missing. When <code>DashboardVersion</code> is specified in <code>GetDashboard(IncludeContent=true)</code>, only the target snapshot is signed (no fallback if the image is missing, and the <code>READ</code> role can only read the published version). When a thumbnail is bound in the <code>UpdateDashboard</code> response, the bound thumbnail is directly signed.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/snapshot-thumbnail/demo.webp">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/snapshot-thumbnail/demo.webp</a></p>
             */
            public Builder thumbnailUrl(String thumbnailUrl) {
                this.thumbnailUrl = thumbnailUrl;
                return this;
            }

            /**
             * <p>The display title of the dashboard, which is 1 to 128 characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>Revenue Overview Dashboard</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public Dashboard build() {
                return new Dashboard(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDashboardResponseBody} extends {@link TeaModel}
     *
     * <p>GetDashboardResponseBody</p>
     */
    public static class Queries extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConnectorId")
        private String connectorId;

        @com.aliyun.core.annotation.NameInMap("DataUpdateTime")
        private Long dataUpdateTime;

        @com.aliyun.core.annotation.NameInMap("Dialect")
        private String dialect;

        @com.aliyun.core.annotation.NameInMap("ExecutionConfig")
        private String executionConfig;

        @com.aliyun.core.annotation.NameInMap("FilterBindings")
        private Object filterBindings;

        @com.aliyun.core.annotation.NameInMap("OutputContract")
        private Object outputContract;

        @com.aliyun.core.annotation.NameInMap("PinnedExecutionId")
        private String pinnedExecutionId;

        @com.aliyun.core.annotation.NameInMap("PinnedFinishedAt")
        private Long pinnedFinishedAt;

        @com.aliyun.core.annotation.NameInMap("QueryId")
        private String queryId;

        @com.aliyun.core.annotation.NameInMap("Sql")
        private String sql;

        private Queries(Builder builder) {
            this.connectorId = builder.connectorId;
            this.dataUpdateTime = builder.dataUpdateTime;
            this.dialect = builder.dialect;
            this.executionConfig = builder.executionConfig;
            this.filterBindings = builder.filterBindings;
            this.outputContract = builder.outputContract;
            this.pinnedExecutionId = builder.pinnedExecutionId;
            this.pinnedFinishedAt = builder.pinnedFinishedAt;
            this.queryId = builder.queryId;
            this.sql = builder.sql;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Queries create() {
            return builder().build();
        }

        /**
         * @return connectorId
         */
        public String getConnectorId() {
            return this.connectorId;
        }

        /**
         * @return dataUpdateTime
         */
        public Long getDataUpdateTime() {
            return this.dataUpdateTime;
        }

        /**
         * @return dialect
         */
        public String getDialect() {
            return this.dialect;
        }

        /**
         * @return executionConfig
         */
        public String getExecutionConfig() {
            return this.executionConfig;
        }

        /**
         * @return filterBindings
         */
        public Object getFilterBindings() {
            return this.filterBindings;
        }

        /**
         * @return outputContract
         */
        public Object getOutputContract() {
            return this.outputContract;
        }

        /**
         * @return pinnedExecutionId
         */
        public String getPinnedExecutionId() {
            return this.pinnedExecutionId;
        }

        /**
         * @return pinnedFinishedAt
         */
        public Long getPinnedFinishedAt() {
            return this.pinnedFinishedAt;
        }

        /**
         * @return queryId
         */
        public String getQueryId() {
            return this.queryId;
        }

        /**
         * @return sql
         */
        public String getSql() {
            return this.sql;
        }

        public static final class Builder {
            private String connectorId; 
            private Long dataUpdateTime; 
            private String dialect; 
            private String executionConfig; 
            private Object filterBindings; 
            private Object outputContract; 
            private String pinnedExecutionId; 
            private Long pinnedFinishedAt; 
            private String queryId; 
            private String sql; 

            private Builder() {
            } 

            private Builder(Queries model) {
                this.connectorId = model.connectorId;
                this.dataUpdateTime = model.dataUpdateTime;
                this.dialect = model.dialect;
                this.executionConfig = model.executionConfig;
                this.filterBindings = model.filterBindings;
                this.outputContract = model.outputContract;
                this.pinnedExecutionId = model.pinnedExecutionId;
                this.pinnedFinishedAt = model.pinnedFinishedAt;
                this.queryId = model.queryId;
                this.sql = model.sql;
            } 

            /**
             * <p>The data source connector ID.</p>
             * 
             * <strong>example:</strong>
             * <p>conn_0123456789abcdef</p>
             */
            public Builder connectorId(String connectorId) {
                this.connectorId = connectorId;
                return this;
            }

            /**
             * <p>The data update time.</p>
             * 
             * <strong>example:</strong>
             * <p>1795140360000</p>
             */
            public Builder dataUpdateTime(Long dataUpdateTime) {
                this.dataUpdateTime = dataUpdateTime;
                return this;
            }

            /**
             * <p>The SQL dialect.</p>
             * 
             * <strong>example:</strong>
             * <p>MYSQL</p>
             */
            public Builder dialect(String dialect) {
                this.dialect = dialect;
                return this;
            }

            /**
             * <p>The JSON string for the execution configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;params&quot;:[],&quot;variables&quot;:[{&quot;name&quot;:&quot;region&quot;,&quot;type&quot;:&quot;STRING&quot;}],&quot;filterBindings&quot;:[{&quot;filterId&quot;:&quot;region&quot;,&quot;paramName&quot;:&quot;region&quot;}],&quot;outputContract&quot;:{&quot;mode&quot;:&quot;STRICT&quot;,&quot;columns&quot;:[{&quot;name&quot;:&quot;revenue&quot;,&quot;physicalType&quot;:&quot;DECIMAL&quot;,&quot;nullable&quot;:false,&quot;role&quot;:&quot;MEASURE&quot;}]}}</p>
             */
            public Builder executionConfig(String executionConfig) {
                this.executionConfig = executionConfig;
                return this;
            }

            /**
             * <p>The list of filter bindings.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;filterId&quot;:&quot;region&quot;,&quot;paramName&quot;:&quot;region&quot;}]</p>
             */
            public Builder filterBindings(Object filterBindings) {
                this.filterBindings = filterBindings;
                return this;
            }

            /**
             * <p>The output contract.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;mode&quot;:&quot;STRICT&quot;,&quot;columns&quot;:[{&quot;name&quot;:&quot;revenue&quot;,&quot;physicalType&quot;:&quot;DECIMAL&quot;,&quot;nullable&quot;:false,&quot;role&quot;:&quot;MEASURE&quot;}]}</p>
             */
            public Builder outputContract(Object outputContract) {
                this.outputContract = outputContract;
                return this;
            }

            /**
             * <p>The pinned execution ID.</p>
             * 
             * <strong>example:</strong>
             * <p>dqe_exampleOpaqueExecutionToken01</p>
             */
            public Builder pinnedExecutionId(String pinnedExecutionId) {
                this.pinnedExecutionId = pinnedExecutionId;
                return this;
            }

            /**
             * <p>The completion time of the pinned execution.</p>
             * 
             * <strong>example:</strong>
             * <p>1795140270000</p>
             */
            public Builder pinnedFinishedAt(Long pinnedFinishedAt) {
                this.pinnedFinishedAt = pinnedFinishedAt;
                return this;
            }

            /**
             * <p>The query ID.</p>
             * 
             * <strong>example:</strong>
             * <p>q_revenue_daily</p>
             */
            public Builder queryId(String queryId) {
                this.queryId = queryId;
                return this;
            }

            /**
             * <p>The SQL template for the query.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT dt, revenue FROM daily_revenue ORDER BY dt DESC LIMIT 30</p>
             */
            public Builder sql(String sql) {
                this.sql = sql;
                return this;
            }

            public Queries build() {
                return new Queries(this);
            } 

        } 

    }
}
