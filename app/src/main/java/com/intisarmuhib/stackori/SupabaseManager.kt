package com.intisarmuhib.stackori

import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.intisarmuhib.stackori.models.Project
import com.intisarmuhib.stackori.models.Task
import com.intisarmuhib.stackori.models.VaultItem

object SupabaseManager {
    private val client: SupabaseClient = createSupabaseClient(
        supabaseUrl = "https://pldjrntlicwtfwbvrbfx.supabase.co",
        supabaseKey = "sb_publishable_fVDot2QeocO0qUGBaezrRg_ZUKkroPM"
    ) {
        install(Auth)
        install(Postgrest)
    }

    private val auth = client.auth
    private val db = client.postgrest

    @JvmStatic
    fun getCurrentUserId(): String? = auth.currentUserOrNull()?.id

    @JvmStatic
    fun signUp(email: String, password: String, callback: AuthCallback) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                auth.signUpWith(Email) {
                    this.email = email
                    this.password = password
                }
                withContext(Dispatchers.Main) {
                    callback.onSuccess()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    callback.onError(e.localizedMessage ?: "Unknown error")
                }
            }
        }
    }

    @JvmStatic
    fun login(email: String, password: String, callback: AuthCallback) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                auth.signInWith(Email) {
                    this.email = email
                    this.password = password
                }
                withContext(Dispatchers.Main) {
                    callback.onSuccess()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    callback.onError(e.localizedMessage ?: "Unknown error")
                }
            }
        }
    }

    @JvmStatic
    fun logout(callback: AuthCallback) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                auth.signOut()
                withContext(Dispatchers.Main) {
                    callback.onSuccess()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    callback.onError(e.localizedMessage ?: "Logout failed")
                }
            }
        }
    }

    @JvmStatic
    fun fetchProjects(callback: DbCallback<List<Project>>) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val projects = db.from("projects").select().decodeList<Project>()
                withContext(Dispatchers.Main) {
                    callback.onSuccess(projects)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    callback.onError(e.localizedMessage ?: "Failed to fetch projects")
                }
            }
        }
    }

    @JvmStatic
    fun fetchTasks(callback: DbCallback<List<Task>>) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val tasks = db.from("tasks").select().decodeList<Task>()
                withContext(Dispatchers.Main) {
                    callback.onSuccess(tasks)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    callback.onError(e.localizedMessage ?: "Failed to fetch tasks")
                }
            }
        }
    }

    @JvmStatic
    fun fetchVaultItems(callback: DbCallback<List<VaultItem>>) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val items = db.from("vault").select().decodeList<VaultItem>()
                withContext(Dispatchers.Main) {
                    callback.onSuccess(items)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    callback.onError(e.localizedMessage ?: "Failed to fetch vault items")
                }
            }
        }
    }

    @JvmStatic
    fun insertProject(project: Project, callback: AuthCallback) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                db.from("projects").insert(project)
                withContext(Dispatchers.Main) {
                    callback.onSuccess()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    callback.onError(e.localizedMessage ?: "Failed to insert project")
                }
            }
        }
    }

    @JvmStatic
    fun insertTask(task: Task, callback: AuthCallback) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                db.from("tasks").insert(task)
                withContext(Dispatchers.Main) {
                    callback.onSuccess()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    callback.onError(e.localizedMessage ?: "Failed to insert task")
                }
            }
        }
    }

    @JvmStatic
    fun insertVaultItem(item: VaultItem, callback: AuthCallback) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                db.from("vault").insert(item)
                withContext(Dispatchers.Main) {
                    callback.onSuccess()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    callback.onError(e.localizedMessage ?: "Failed to insert vault item")
                }
            }
        }
    }

    @JvmStatic
    fun deleteItem(table: String, id: String, callback: AuthCallback) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                db.from(table).delete {
                    filter {
                        eq("id", id)
                    }
                }
                withContext(Dispatchers.Main) {
                    callback.onSuccess()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    callback.onError(e.localizedMessage ?: "Deletion failed")
                }
            }
        }
    }

    interface AuthCallback {
        fun onSuccess()
        fun onError(message: String)
    }

    interface DbCallback<T> {
        fun onSuccess(result: T)
        fun onError(message: String)
    }
}