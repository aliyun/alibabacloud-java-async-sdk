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
 * {@link UpdateDashboardResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateDashboardResponseBody</p>
 */
public class UpdateDashboardResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Dashboard")
    private Dashboard dashboard;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Revision")
    private String revision;

    @com.aliyun.core.annotation.NameInMap("Version")
    private String version;

    private UpdateDashboardResponseBody(Builder builder) {
        this.dashboard = builder.dashboard;
        this.requestId = builder.requestId;
        this.revision = builder.revision;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateDashboardResponseBody create() {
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
     * @return revision
     */
    public String getRevision() {
        return this.revision;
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
        private String revision; 
        private String version; 

        private Builder() {
        } 

        private Builder(UpdateDashboardResponseBody model) {
            this.dashboard = model.dashboard;
            this.requestId = model.requestId;
            this.revision = model.revision;
            this.version = model.version;
        } 

        /**
         * <p>The dashboard metadata.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;DashboardId&quot;:&quot;dash_0123456789abcdef0123456789abcdef&quot;,&quot;Name&quot;:&quot;revenue-overview&quot;,&quot;Title&quot;:&quot;Revenue Overview Dashboard (Quarterly)&quot;,&quot;Description&quot;:&quot;Displays quarterly revenue and year-over-year changes by region.&quot;,&quot;LatestVersion&quot;:&quot;2&quot;,&quot;PublishedVersion&quot;:&quot;1&quot;,&quot;Permission&quot;:&quot;OWNER&quot;,&quot;Revision&quot;:&quot;dash_0123456789abcdef0123456789abcdef.3&quot;,&quot;GmtCreate&quot;:1795140000000,&quot;GmtModified&quot;:1795140600000}</p>
         */
        public Builder dashboard(Dashboard dashboard) {
            this.dashboard = dashboard;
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
         * <p>The updated concurrency control version number.</p>
         * 
         * <strong>example:</strong>
         * <p>dash_0123456789abcdef0123456789abcdef.3</p>
         */
        public Builder revision(String revision) {
            this.revision = revision;
            return this;
        }

        /**
         * <p>The new version number.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder version(String version) {
            this.version = version;
            return this;
        }

        public UpdateDashboardResponseBody build() {
            return new UpdateDashboardResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link UpdateDashboardResponseBody} extends {@link TeaModel}
     *
     * <p>UpdateDashboardResponseBody</p>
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
             * <p>The ID of the dashboard.</p>
             * 
             * <strong>example:</strong>
             * <p>dash_0123456789abcdef0123456789abcdef</p>
             */
            public Builder dashboardId(String dashboardId) {
                this.dashboardId = dashboardId;
                return this;
            }

            /**
             * <p>The dashboard description.</p>
             * 
             * <strong>example:</strong>
             * <p>Displays daily revenue and order trends for core channels</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>1795140000000</p>
             */
            public Builder gmtCreate(Long gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The last modified time.</p>
             * 
             * <strong>example:</strong>
             * <p>1795140300000</p>
             */
            public Builder gmtModified(Long gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The latest version number.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder latestVersion(String latestVersion) {
                this.latestVersion = latestVersion;
                return this;
            }

            /**
             * <p>The URL name.</p>
             * 
             * <strong>example:</strong>
             * <p>revenue-dashboard</p>
             */
            public Builder name(String name) {
                this.name = name;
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
             * <p>The published version number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder publishedVersion(String publishedVersion) {
                this.publishedVersion = publishedVersion;
                return this;
            }

            /**
             * <p>The concurrency control version number.</p>
             * 
             * <strong>example:</strong>
             * <p>dash_0123456789abcdef0123456789abcdef.2</p>
             */
            public Builder revision(String revision) {
                this.revision = revision;
                return this;
            }

            /**
             * <p>The temporary signed access URL for the dashboard thumbnail (WebP image, recommended size 1200×630, no pixel size limit enforced by the server). Not returned if no thumbnail has been generated. In common metadata and list queries: <code>READ</code> only reads the published version; <code>OWNER</code> and <code>EDIT</code> prioritize reading the latest version and fall back to the published version if the image is missing. In <code>GetDashboard(IncludeContent=true)</code> with a specified <code>DashboardVersion</code>, only the target snapshot is signed (no fallback if the image is missing, and <code>READ</code> can only read the published version). In <code>UpdateDashboard</code>, the response for binding a thumbnail directly signs the thumbnail bound in this request.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/snapshot-thumbnail/demo.webp">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/snapshot-thumbnail/demo.webp</a></p>
             */
            public Builder thumbnailUrl(String thumbnailUrl) {
                this.thumbnailUrl = thumbnailUrl;
                return this;
            }

            /**
             * <p>The display title.</p>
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
}
