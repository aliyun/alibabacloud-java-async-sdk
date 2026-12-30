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
 * {@link CreateDashboardResponseBody} extends {@link TeaModel}
 *
 * <p>CreateDashboardResponseBody</p>
 */
public class CreateDashboardResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Dashboard")
    private Dashboard dashboard;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Version")
    private String version;

    private CreateDashboardResponseBody(Builder builder) {
        this.dashboard = builder.dashboard;
        this.requestId = builder.requestId;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDashboardResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dashboard
     */
    public Dashboard getDashboard() {
        return this.dashboard;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return version
     */
    public String getVersion() {
        return this.version;
    }

    public static final class Builder {
        private Dashboard dashboard; 
        private String requestId; 
        private String version; 

        private Builder() {
        } 

        private Builder(CreateDashboardResponseBody model) {
            this.dashboard = model.dashboard;
            this.requestId = model.requestId;
            this.version = model.version;
        } 

        /**
         * <p>The metadata object of the created dashboard.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;DashboardId&quot;:&quot;dash_0123456789abcdef0123456789abcdef&quot;,&quot;Name&quot;:&quot;revenue-dashboard&quot;,&quot;Title&quot;:&quot;Revenue overview dashboard&quot;,&quot;Description&quot;:&quot;Displays the daily revenue and order trends of core channels.&quot;,&quot;LatestVersion&quot;:&quot;1&quot;,&quot;Permission&quot;:&quot;OWNER&quot;,&quot;Revision&quot;:&quot;dash_0123456789abcdef0123456789abcdef.1&quot;,&quot;GmtCreate&quot;:1795140000000,&quot;GmtModified&quot;:1795140000000}</p>
         */
        public Builder dashboard(Dashboard dashboard) {
            this.dashboard = dashboard;
            return this;
        }

        /**
         * <p>The unique identity of the request, which is used for Tracing Analysis and troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The initial version number generated for the newly created dashboard, which is usually 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder version(String version) {
            this.version = version;
            return this;
        }

        public CreateDashboardResponseBody build() {
            return new CreateDashboardResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateDashboardResponseBody} extends {@link TeaModel}
     *
     * <p>CreateDashboardResponseBody</p>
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
             * <p>The description of the dashboard. It can be up to 2,000 characters in length. If not set, it is an empty string.</p>
             * 
             * <strong>example:</strong>
             * <p>Displays the daily revenue and order trends of core channels</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The time when the dashboard was created (UNIX timestamp in milliseconds).</p>
             * 
             * <strong>example:</strong>
             * <p>1795140000000</p>
             */
            public Builder gmtCreate(Long gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The time when the dashboard was last modified (UNIX timestamp in milliseconds).</p>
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
             * <p>The URL name of the dashboard, which must be unique within the same tenant. It contains only lowercase letters, digits, underscores, and hyphens, and must be 1 to 128 characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>revenue-dashboard</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The permission level of the current caller for the dashboard. Valid values: OWNER (owner, including the override right of the primary account administrator), EDIT (editable), and READ (read-only).</p>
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
             * <p>The concurrency control version number of the dashboard (opaque string). You must pass it as is for ExpectedRevision when performing subsequent write operations.</p>
             * 
             * <strong>example:</strong>
             * <p>dash_0123456789abcdef0123456789abcdef.2</p>
             */
            public Builder revision(String revision) {
                this.revision = revision;
                return this;
            }

            /**
             * <p>The temporary signed access URL for the dashboard thumbnail (WebP image, recommended size 1200×630, no pixel size limit enforced by the server). This field is not returned if the thumbnail has not been generated. In common metadata and list queries: READ reads only the published version. OWNER or EDIT prioritizes reading the latest version and falls back to the published version if the image is missing. When DashboardVersion is specified in GetDashboard(IncludeContent=true), only the target snapshot is signed (no fallback if the image is missing, and READ can only read the published version). When UpdateDashboard binds a thumbnail, the response directly signs the bound thumbnail.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/snapshot-thumbnail/demo.webp">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/snapshot-thumbnail/demo.webp</a></p>
             */
            public Builder thumbnailUrl(String thumbnailUrl) {
                this.thumbnailUrl = thumbnailUrl;
                return this;
            }

            /**
             * <p>The display title of the dashboard. It must be 1 to 128 characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>Revenue overview dashboard</p>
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
}
